import React from 'react';
import { List, NavBar, DatePickerView  } from 'antd-mobile';
import { Drawer, Icon, Modal, Toast, Menu, ActivityIndicator } from 'antd-mobile';

const Item = List.Item;
const Brief = Item.Brief;

class Admin extends React.Component {

  constructor(props) {
    super(props)
    this.state = {
      date: new Date(),
      orderList: [],
      listNum: 0,
    }
  }

  componentDidMount() {
    this.getList()
  }

  getList() {
    let _this = this
    let year = this.state.date.getFullYear()
    let month = this.state.date.getMonth() + 1
    fetch(`/order/adminFindInfo?year=${year}&month=${month}`)
      .then(function(response) {
        return response.json()
      }).then(function(json) {
        console.log('parsed json', json.data)
        _this.setState({
          orderList: json.data
        })
      }).catch(function(ex) {
        console.log('parsing failed', ex)
      })
  }

  onChange = (value) => {
    this.setState({date: value})
    this.getList()
  };

  onValueChange = (...args) => {
    // console.log(args);
  };

  render() {
    // console.log(this.state.orderList)
    return (
      <div>
        <NavBar
          mode="light"
          onLeftClick={this.handleClick}
          className="single-top-nav-bar"
        >
          管理中心
        </NavBar>

        <DatePickerView
          value={this.state.value}
          onChange={this.onChange}
          onValueChange={this.onValueChange}
          mode="month"
          value={this.state.date}
        />

        <List renderHeader={() => '送餐记录统计'} className="my-list">
        {
          this.state.orderList.map((v, k) => {
            return (
              <Item 
              key={k}
              multipleLine
              >
                手机号：{v.sender_phone} 
                <Brief>订单数：{v.num} 金额：￥{v.num * 0.5}</Brief>
              </Item>
            )
          })
        }
        </List>
      </div>
    );
  }
}

export default Admin;