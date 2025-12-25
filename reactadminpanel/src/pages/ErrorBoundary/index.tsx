import { Button } from '@mui/material';
import React, { Component } from 'react';

interface Props {
  children: React.ReactNode;
}

interface State {
  hasError: boolean;
}

export class ErrorBoundary extends Component<Props, State> {
  constructor(props: Props) {
    super(props);
    this.state = { hasError: false };
  }

  // componentDidCatch(error: Error, errorInfo: ErrorInfo) {
  //   // console.error('ErrorBoundary caught an error: ', error, errorInfo);
  //   this.setState({ hasError: true });
  // }

  reload = () => {
    window.location.reload();
  };

  render() {
    if (this.state.hasError) {
      return (
        <div>
          <h1>Something went wrong.</h1>
          <Button onClick={this.reload}>Reload</Button>
        </div>
      );
    }

    return this.props.children;
  }
}
