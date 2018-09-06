import React from 'react';
import { List, InputItem, Toast, Button, WhiteSpace, NavBar } from 'antd-mobile';
import { withCookies} from 'react-cookie';
import { withRouter } from "react-router-dom";
import { createForm } from 'rc-form';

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
    // 获取信息
    let openid, phone, studentId, studentName, address
    openid = this.state.openid
    phone = this.state.value
    this.props.form.validateFields((error, value) => {
      studentId = value.studentId
      studentName = value.studentName
      address = value.address
    })
    if(!openid || !phone || !studentId || !studentName || !address) {
      Toast.info('请填写所有表单', 1)
    }

    const { cookies } = this.props;
    let setDate = new Date()
    setDate.setMonth(setDate.getMonth() + 3)
    let _this = this
    // 输入正确
    if (this.state.hasError === false) {
      // 发送请求到接口，储存数据
      fetch(`/order/saveSender?senderOpenid=${openid}&senderPhone=${phone}&studentId=${studentId}&studentName=${studentName}&address=${address}`)
      .then(function(response) {
        return response.json()
      }).then(function(json) {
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
        Toast.info('系统错误，请稍后再试', 1)
      })
    } else {
      this.onErrorClick()
    }
  }

  render() {
    const { getFieldProps } = this.props.form;
    return (
      <div>
        <NavBar mode="dark">登记信息</NavBar>
        <WhiteSpace size="xl" />
        <List renderHeader={() => '请登记您的支付宝账号（手机号），佣金将下发至支付宝'}>
          <InputItem
            type="phone"
            placeholder="11位数字"
            error={this.state.hasError}
            onErrorClick={this.onErrorClick}
            onChange={this.onChange}
            value={this.state.value}
          >支付宝账号（手机号码）</InputItem>
        </List>
        <WhiteSpace />

        <List renderHeader={() => '请输入其它必要信息，您送餐我们更加放心'}>
          <InputItem
            {...getFieldProps('studentName')}
            placeholder=""
          >姓名</InputItem>
          <InputItem
            {...getFieldProps('studentId')}
            placeholder=""
          >学生证号码</InputItem>
          <InputItem
            {...getFieldProps('address')}
            placeholder="xx楼xxx宿舍"
          >楼号与宿舍号</InputItem>
        </List>

        <WhiteSpace size="xl" />
        <Button type="primary" onClick={this.submitHandler.bind(this)}>提交</Button>
      </div>
    );
  }
}

export default  withRouter(withCookies(createForm()(Login)));