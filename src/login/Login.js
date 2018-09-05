import React from 'react';
import { List, InputItem, Toast, Button, WhiteSpace, NavBar } from 'antd-mobile';
import { withCookies} from 'react-cookie';
import { withRouter } from "react-router-dom";

class Login extends React.Component {
  
  constructor(props) {
    super(props)
    const { cookies } = this.props;
    this.state = {
      hasError: true,
      value: '',
      openid: cookies.get('openid'),
      history: this.props.history
    }
  }

  componentDidMount(props) {
    //获取openid
    // cookie
    const { cookies } = this.props;
    let setDate = new Date()
    setDate.setMonth(setDate.getMonth() + 3)
    cookies.set('openid', this.state.openid, {
      path: '/',
      expires: setDate
    })
  }

  onErrorClick = () => {
    if (this.state.hasError) {
      Toast.info('请输入11位手机号', 1);
    }
  }

  onChange = (value) => {
    if (value.replace(/\s/g, '').length < 11) {
      this.setState({
        hasError: true,
      });
    } else {
      this.setState({
        hasError: false,
      });
    }
    this.setState({
      value,
    });
  }

  submitHandler() {
    const { cookies } = this.props;
    let setDate = new Date()
    setDate.setMonth(setDate.getMonth() + 3)
    let _this = this
    // 输入正确
    if (this.state.hasError === false) {
      // 发送请求到接口，储存数据
      fetch(`/order/saveSender?openid=${this.state.openid}&phone=${this.state.value}`)
      .then(function(response) {
        return response.json()
      }).then(function(json) {
        // console.log('parsed json', json)
        // 储存cookie
        if(json.code === 0) {
          cookies.set('logined', 'true', {
            path: '/',
            expires: setDate
          })
          // 路由跳转
          _this.state.history.push('/')
        } else {
          _this.onErrorClick()
        }
      }).catch(function(ex) {
        console.log('parsing failed', ex)
      })
    } else {
      this.onErrorClick()
    }
  }

  render() {
    return (
      <div>
        <NavBar mode="dark">登记信息</NavBar>
        <WhiteSpace size="xl" />
        <List renderHeader={() => '请登记您的手机号（微信同号），佣金将下发至该手机号码'}>
          <InputItem
            type="phone"
            placeholder="11位数字"
            error={this.state.hasError}
            onErrorClick={this.onErrorClick}
            onChange={this.onChange}
            value={this.state.value}
          >手机号码</InputItem>
        </List>
        <WhiteSpace size="xl" />
        <Button type="primary" onClick={this.submitHandler.bind(this)}>提交</Button>
      </div>
    );
  }
}

export default  withRouter(withCookies(Login));