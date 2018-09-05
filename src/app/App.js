import React, { Component } from 'react';
import AppTab from '../apptab/AppTab'
import Login from '../login/Login'
import Client from '../client/Client'
import Admin from '../admin/Admin'
import { CookiesProvider } from 'react-cookie';
import './App.css';
import { BrowserRouter as Router, Route } from "react-router-dom";

class App extends Component {

  render() {
    return (
      <Router>
        <div>
          <CookiesProvider>
            <Route exact path="/" component={AppTab} />
            <Route path="/login" component={Login} />
            <Route path="/client" component={Client} />
            <Route path="/admin" component={Admin} />
          </CookiesProvider>
        </div>
      </Router>
    );
  }
}

export default App;
