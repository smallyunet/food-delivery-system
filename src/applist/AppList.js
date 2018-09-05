import React from 'react';
import { Drawer, List, NavBar, Icon, Modal, Toast } from 'antd-mobile';
import { withCookies } from 'react-cookie';
import './AppList.css'

const Item = List.Item;
const Brief = Item.Brief;
const alert = Modal.alert;

class AppList extends React.Component {
  constructor(props) {
    super(props);

    this.state = {
      docked: false,
      orderList: [],
      departmentId: -1,
      reflesh: 0,
    };

    this.orderHandler = this.orderHandler.bind(this)
    this.selectDepartment = this.selectDepartment.bind(this)
  }

  componentDidMount() {
    this.getOrderList()
  }

  getOrderList() {
    // 发送请求
    fetch('/order/findAllOrder')
      .then(response => {
        return response.json()
      }).then(json => {

        // 再次发送请求，获取其它参数
        json.data.map(i => {
          fetch('/order/findInfoByOrderId?orderId=' + i.order_id)
            .then(response => {
              return response.json()
            }).then(json => {
              // console.log(json.data)
              Object.assign(i, json.data)
              this.setState({ reflesh: 0 })
            })
        })

        this.setState({ orderList: json.data })
      }).catch(ex => {
        console.log('parsing failed', ex)
      })
  }

  onDock = (d) => {
    this.setState({
      [d]: !this.state[d],
    });
  }

  orderHandler(name, id) {
    const { cookies } = this.props;
    let openid = cookies.get('openid')
    let _this = this
    alert(name + '的订单', '确定要配送该订单吗？', [
      { text: '取消', onPress: () => { } },
      {
        text: '确定', onPress: () => {
          fetch(`/order/saveDistribution?orderId=${id}&senderOpenId=${openid}`)
            .then(function (response) {
              return response.json()
            }).then(function (json) {
              // console.log('parsed json', json)
              if (json.code === 0) {  // 成功
                Toast.info('操作成功', 1);
                _this.getOrderList()
              } else {
                Toast.info('操作失败', 1);
              }
            }).catch(function (ex) {
              console.log('parsing failed', ex)
            })
        }
      },
    ])
  }

  selectDepartment(i) {
    Toast.info(i + '号楼的订单', 0.5);
    this.setState({ departmentId: i })
  }

  render() {

    let departmentSet = new Set()
    this.state.orderList.map(i => {
      if(i.order_status === 0 && i.pay_status === 1) {
        departmentSet.add(i.buyer_department)
      }
    })
    let departmentArr = Array.from(departmentSet).sort()

    const sidebar = (
      <List>
         <List.Item key="-1" onClick={() => { this.selectDepartment(-1) }}>
            全部
          </List.Item>
        {
          departmentArr.map(i => {
            return (
              <List.Item key={i} onClick={() => { this.selectDepartment(i) }}>
                {i}号楼
              </List.Item>
            )
          })
        }
      </List>
    );

    // console.log(this.state.orderList)

    return (
      <div style={{ height: '100%' }}>
        <NavBar leftContent="列表" onLeftClick={() => this.onDock('docked')}>
          待配送订单列表
        </NavBar>
        <Drawer
          className="my-drawer"
          style={{ minHeight: document.documentElement.clientHeight }}
          contentStyle={{ color: '#A6A6A6', textAlign: 'center', paddingTop: 0 }}
          sidebarStyle={{ border: '1px solid #ddd' }}
          sidebar={sidebar}
          docked={this.state.docked}
        >
          <List className="my-list">
            {
              this.state.orderList.map((v, i) => {
                if (v.order_status === 0 && v.pay_status === 1 && (this.state.departmentId == -1 || this.state.departmentId == v.buyer_department)) {
                  return (<Item
                    multipleLine
                    onClick={() => {
                      this.orderHandler(v.buyer_name, v.order_id)
                    }}
                    key={i}
                  >
                    {v.category_name} {v.product_name}
                    <Brief>{v.buyer_department}号楼 {v.buyer_room}房间 {v.buyer_name}</Brief>
                  </Item>)
                }
              })
            }
          </List>
        </Drawer>
      </div>
    );
  }
}

export default withCookies(AppList)