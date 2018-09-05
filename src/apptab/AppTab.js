import React from 'react';
import { TabBar } from 'antd-mobile';
import AppList from '../applist/AppList'
import MyList from '../mylist/MyList'
import User from '../user/User'
import { withCookies} from 'react-cookie';
import { withRouter } from "react-router-dom";
import './AppTab.css'
import { observer } from 'mobx-react'
import { observable, computed, action } from 'mobx';

// mobx
class Data {
  @observable myListNum = 0

  @action.bound
  updateListNum(num) {
    this.myListNum = num
  }
}
const store = new Data()

class AppTab extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      selectedTab: 'redTab',
      hidden: false,
      openid: 'abcde',
    };
  }

  componentDidMount(props) {

    const { cookies } = this.props;
    let setDate = new Date()
    setDate.setMonth(setDate.getMonth() + 3)
    cookies.set('openid', this.state.openid, {
      path: '/',
      expires: setDate
    })

    let _this = this
    if(!cookies.get('logined')) {
      fetch(`/order/getPhoneByOpenid?openid=${this.state.openid}`)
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
        } else {
          _this.props.history.push('/login')
        }
      }).catch(function(ex) {
        console.log('parsing failed', ex)
      })
    }
    
    // 如果没有cookie
    // 从接口请求数据，如果没有结果
    // 跳转到登记页面
  }

  render() {

    // console.log(store.myListNum)

    return (
      <div style={{ position: 'fixed', height: '100%', width: '100%', top: 0 }}>
        <TabBar
          unselectedTintColor="#949494"
          tintColor="#33A3F4"
          barTintColor="white"
          tabBarPosition="bottom"
          hidden={this.state.hidden}
          prerenderingSiblingsNumber={0}
        >
          <TabBar.Item
            icon={
              <div style={{
                width: '22px',
                height: '22px',
                background: 'url(https://gw.alipayobjects.com/zos/rmsportal/BTSsmHkPsQSPTktcXyTV.svg) center center /  21px 21px no-repeat' }}
              />
            }
            selectedIcon={
              <div style={{
                width: '22px',
                height: '22px',
                background: 'url(https://gw.alipayobjects.com/zos/rmsportal/ekLecvKBnRazVLXbWOnE.svg) center center /  21px 21px no-repeat' }}
              />
            }
            title="订单列表"
            key="Dingdan"
            selected={this.state.selectedTab === 'redTab'}
            onPress={() => {
              this.setState({
                selectedTab: 'redTab',
              });
            }}
            data-seed="logId1"
          >
            <AppList />
          </TabBar.Item>

          <TabBar.Item
            icon={{ uri: 'https://zos.alipayobjects.com/rmsportal/asJMfBrNqpMMlVpeInPQ.svg' }}
            selectedIcon={{ uri: 'https://zos.alipayobjects.com/rmsportal/gjpzzcrPMkhfEqgbYvmN.svg' }}
            title="我的订单"
            key="my"
            selected={this.state.selectedTab === 'yellowTab'}
            onPress={() => {
              this.setState({
                selectedTab: 'yellowTab',
              });
            }}
            badge={store.myListNum}
          >
            <MyList mobx={store} />
          </TabBar.Item>

          <TabBar.Item
            icon={
              <div style={{
                width: '22px',
                height: '22px',
                background: 'url(https://zos.alipayobjects.com/rmsportal/psUFoAMjkCcjqtUCNPxB.svg) center center /  21px 21px no-repeat' }}
              />
            }
            selectedIcon={
              <div style={{
                width: '22px',
                height: '22px',
                background: 'url(https://zos.alipayobjects.com/rmsportal/IIRLrXXrFAhXVdhMWgUI.svg) center center /  21px 21px no-repeat' }}
              />
            }
            title="用户中心"
            key="Yongyu"
            selected={this.state.selectedTab === 'greenTab'}
            onPress={() => {
              this.setState({
                selectedTab: 'greenTab',
              });
            }}
          >
            <User />
          </TabBar.Item>

        </TabBar>
      </div>
    );
  }
}

export default withRouter(withCookies(AppTab));