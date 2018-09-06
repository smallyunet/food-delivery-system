import React from 'react';
import { List, NavBar, Modal, Toast, Menu, ActivityIndicator } from 'antd-mobile';
import { withCookies} from 'react-cookie';
import './Client.css'

const Item = List.Item;
const Brief = Item.Brief;
const alert = Modal.alert;

const data = [
  {
    value: '1',
    label: '未确认订单',
  }, {
    value: '2',
    label: '已确认订单',
  },
];

class Client extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      orderList: [],
      departmentId: -1,
      initData: '',
      show: false,
      myListType: 1,
      openid: 'ab',
      reflesh: 0,
    };

    this.orderHandler = this.orderHandler.bind(this)
  }

  componentDidMount() {
    // 进来先获取openid
    const { cookies } = this.props;
    let setDate = new Date()
    setDate.setMonth(setDate.getMonth() + 3)
    cookies.set('openid', 'ab', {
      path: '/',
      expires: setDate
    })
    this.getOrderList()
  }

  getOrderList() {
    fetch(`/order/findOrderByBuyerOpenid?buyerOpenid=${this.state.openid}`)
    .then(response => {
      return response.json()
    }).then(json => {
        
      this.setState({ 
        orderList: json.data
      })

    }).catch(ex => {
      console.log('parsing failed', ex)
    })
  }

  orderHandler(name, id) {
    let _this = this
    alert(name, '确认收到该订单吗？', [
      { text: '否', onPress: () => {}},
      { text: '是', onPress: () => {
        fetch(`/order/updateOneOK?orderId=${id}`)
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
      }},
    ])
  }

  onChange = (value) => {
    this.getOrderList()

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

    // console.log(this.state.orderList)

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
                    if(v.order_status != 2) {
                      this.orderHandler(v.product_name, v.order_id)
                    }
                  }}
                  key={i}
                >
                  {v.order_id}号订单 {v.category_name} {v.product_name}
                  <Brief>手机号码 {v.buyer_phone} 于 {new Date(v.update_time).getHours()}:{new Date(v.update_time).getMinutes()} 接单</Brief>
                </Item>)
              }
          })
        }
        </List>
      </div>
    );
  }
}

export default withCookies(Client)