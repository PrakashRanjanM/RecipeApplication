declare module 'superagent-mock' {
    import * as superagent from 'superagent';
  
    interface Config {
      pattern: string;
      fixtures: (match: any, params: any, headers: any) => any;
      get?: (match: any, data: any) => any;
      post?: (match: any, data: any) => any;
      put?: (match: any, data: any) => any;
      delete?: (match: any, data: any) => any;
    }
  
    function superagentMock(agent: superagent.SuperAgentStatic, config: Config[]): {
      unset: () => void;
    };
  
    export = superagentMock;
  }