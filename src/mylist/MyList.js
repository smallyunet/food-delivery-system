import React from 'react';
import { Drawer, List, NavBar, Icon, Modal, Toast, Menu, ActivityIndicator } from 'antd-mobile';
import { withCookies} from 'react-cookie';
import './MyList.css'
import { observer } from 'mobx-react'
import { observable, computed, action } from 'mobx';

const Item = List.Item;
const Brief = Item.Brief;
const alert = Modal.alert;

const data = [
  {
    value: '1',
    label: '未配送订单',
  }, {
    value: '2',
    label: '已配送订单',
  },
];

@observer
class MyList extends React.Component {
  constructor(props) {
    super(props);
    const { cookies } = this.props
    this.state = {
      orderList: [],
      myListNum: 0,
      departmentId: -1,
      initData: '',
      show: false,
      myListType: 1,
      openid: cookies.get('openid'),
      reflesh: 0,
    };

    this.orderHandler = this.orderHandler.bind(this)
  }

  componentDidMount() {
    this.getOrderList()
  }

  componentWillReceiveProps() {
    this.getOrderList()
  }

  getOrderList() {
    fetch(`/order/findOrderByOpenid?openid=${this.state.openid}`)
    .then(response => {
      return response.json()
    }).then(json => {
      let listNumCounter = 0

      // console.log(json)
      // 再次发送请求，获取其它参数
      json.data.map(i => {
        // console.log(i)

        fetch('/order/findOrderByOrderId?orderid=' + i.orderId)
          .then(response => {
            return response.json()
          }).then(json => {
            console.log(json)
            // console.log(json.data)
            Object.assign(i, json.data[0])
            this.setState({ reflesh: 0 }) // 保留
          })
        })
        
      this.setState({ 
        orderList: json.data
      })

    }).catch(ex => {
      console.log('parsing failed', ex)
    })
  }

  getMyListNum() {
    let listNumCounter = 0
    this.state.orderList.map(i => {
      if(i.order_status === 1) {
        listNumCounter++
      }
    })
    this.props.mobx.updateListNum(listNumCounter)
  }

  orderHandler(name, id) {
    alert(name + '的订单', '要取消配送该订单吗？', [
      { text: '否', onPress: () => console.log('cancel') },
      { text: '是', onPress: () => console.log('ok') },
    ])
  }

  onChange = (value) => {
    let label = '';
    data.forEach((dataItem) => {
      if (dataItem.value === value[0]) {
        label = dataItem.label;
        if (dataItem.children && value[1]) {
          dataItem.children.forEach((cItem) => {
            if (cItem.value === value[1]) {
              label += ` ${cItem.label}`;
            }
          });
        }
      }
    });
    this.setState({
      show:false,
      myListType: value[0]
    });
  }

  handleClick = (e) => {
    e.preventDefault(); // Fix event propagation on Android
    this.setState({
      show: !this.state.show,
    });
    // mock for async data loading
    if (!this.state.initData) {
      setTimeout(() => {
        this.setState({
          initData: data,
        });
      }, 500);
    }
  }

  onMaskClick = () => {
    this.setState({
      show: false,
    });
  }

  render() {
    this.getMyListNum()

    // console.log(this.state.orderList)
    // console.log(this.props.mobx.myListNum)
    // this.props.mobx.updateListNum(6)

    // console.log(this.props.mobx.myListNum)

    const { initData, show } = this.state;
    const menuEl = (
      <Menu
        className="single-foo-menu"
        data={initData}
        value={[this.state.myListType]}
        level={1}
        onChange={this.onChange}
        height="90"
      />
    );
    const loadingEl = (
      <div style={{ position: 'absolute', width: '100%', height: document.documentElement.clientHeight * 0.6, display: 'flex', justifyContent: 'center' }}>
        <ActivityIndicator size="large" />
      </div>
    );

    return (
      <div style={{ height: '100%' }}>
        <div className={show ? 'single-menu-active' : ''}>
          <div>
            <NavBar
              leftContent="菜单"
              mode="light"
              onLeftClick={this.handleClick}
              className="single-top-nav-bar"
            >
              我的订单列表
            </NavBar>
          </div>
          {show ? initData ? menuEl : loadingEl : null}
          {show ? <div className="menu-mask" onClick={this.onMaskClick} /> : null}
        </div>

        <List className="my-list">
        {
          this.state.orderList.map((v, i) => {
              if (v.order_status == this.state.myListType) {
                return(<Item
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
      </div>
    );
  }
}

export default withCookies(MyList)