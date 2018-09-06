import React from 'react';
import { List, NavBar, DatePickerView  } from 'antd-mobile';
import { withCookies} from 'react-cookie';

const Item = List.Item;

class User extends React.Component {

  constructor(props) {
    super(props)
    const { cookies } = this.props
    this.state = {
      date: new Date(),
      openid: cookies.get('openid'),
      orderList: [],
      listNum: 0,
    }
  }

  componentDidMount() {
    let _this = this
    fetch(`/order/findByOpenid?openid=${this.state.openid}`)
      .then(function(response) {
        return response.json()
      }).then(function(json) {
        // console.log('parsed json', json)
        let num = 0
        json.data.map(i => {
          let dateTemp = new Date(i.create_time)
          if(dateTemp.getFullYear() === _this.state.date.getFullYear() && dateTemp.getMonth() === _this.state.date.getMonth()) {
            num++
          }
          return 0
        })
        _this.setState({
          orderList: json.data,
          listNum: num
        })
      }).catch(function(ex) {
        console.log('parsing failed', ex)
      })
  }

  onChange = (value) => {
    // console.log(value);
    let num = 0
    this.state.orderList.map(i => {
      let dateTemp = new Date(i.create_time)
      if(dateTemp.getFullYear() === value.getFullYear() && dateTemp.getMonth() === value.getMonth()) {
        num++
      }
      return 0
    })
    this.setState({ date: value, listNum: num });
  };

  onValueChange = (...args) => {
    // console.log(args);
  };

  render() {
    return (
      <div>
        <NavBar
          mode="light"
          onLeftClick={this.handleClick}
          className="single-top-nav-bar"
        >
          用户中心
        </NavBar>

        <DatePickerView
          value={this.state.value}
          onChange={this.onChange}
          onValueChange={this.onValueChange}
          mode="month"
          value={this.state.date}
        />

        <List renderHeader={() => '送餐记录统计'} className="my-list">
          <Item
              thumb="https://zos.alipayobjects.com/rmsportal/UmbJMbWOejVOpxe.png"
            >
              订单总数：{this.state.listNum}
          </Item>
          <Item
            thumb="https://zos.alipayobjects.com/rmsportal/dNuvNrtqUztHCwM.png" 
          >
            总佣金数：￥{this.state.listNum * 0.5}
          </Item>
        </List>
      </div>
    );
  }
}

export default withCookies(User);