//package org.apache.dubbo.rpc;
//
//import org.apache.dubbo.common.URL;
//import org.apache.dubbo.rpc.model.ScopeModel;
//import org.apache.dubbo.rpc.model.ScopeModelUtil;
//
//public class ProxyFactory$Adaptive implements ProxyFactory {
//
//    public Object getProxy(Invoker invoker) throws org.apache.dubbo.rpc.RpcException {
//        if (invoker == null) {
//            throw new IllegalArgumentException("argument == null");
//        }
//        if (invoker.getUrl() == null) {
//            throw new IllegalArgumentException("argument getUrl() == null");
//        }
//        URL url = invoker.getUrl();
//        String extName = url.getParameter("proxy", "javassist");
//        if(extName == null) {
//            throw new IllegalStateException("Failed to get extension (org.apache.dubbo.rpc.ProxyFactory) name from url (" + url.toString() + ") use keys([proxy])");
//        }
//        ScopeModel scopeModel = ScopeModelUtil.getOrDefault(url.getScopeModel(), ProxyFactory.class);
//        ProxyFactory extension = scopeModel.getExtensionLoader(ProxyFactory.class).getExtension(extName);
//        return extension.getProxy(invoker);
//    }
//    public Object getProxy(Invoker invoker, boolean arg1) throws org.apache.dubbo.rpc.RpcException {
//        if (invoker == null) {
//            throw new IllegalArgumentException("Invoker argument == null");
//        }
//        if (invoker.getUrl() == null) {
//            throw new IllegalArgumentException("Invoker argument getUrl() == null");
//        }
//        URL url = invoker.getUrl();
//        String extName = url.getParameter("proxy", "javassist");
//        if(extName == null) throw new IllegalStateException("Failed to get extension (org.apache.dubbo.rpc.ProxyFactory) name from url (" + url.toString() + ") use keys([proxy])");
//        ScopeModel scopeModel = ScopeModelUtil.getOrDefault(url.getScopeModel(), ProxyFactory.class);
//        ProxyFactory extension = scopeModel.getExtensionLoader(org.apache.dubbo.rpc.ProxyFactory.class).getExtension(extName);
//        return extension.getProxy(invoker, arg1);
//    }

//    public org.apache.dubbo.rpc.Invoker getInvoker(java.lang.Object arg0, java.lang.Class arg1, org.apache.dubbo.common.URL arg2) throws org.apache.dubbo.rpc.RpcException {
//        if (arg2 == null) throw new IllegalArgumentException("url == null");
//        org.apache.dubbo.common.URL url = arg2;
//        String extName = url.getParameter("proxy", "javassist");
//        if(extName == null) throw new IllegalStateException("Failed to get extension (org.apache.dubbo.rpc.ProxyFactory) name from url (" + url.toString() + ") use keys([proxy])");
//        ScopeModel scopeModel = ScopeModelUtil.getOrDefault(url.getScopeModel(), org.apache.dubbo.rpc.ProxyFactory.class);
//        org.apache.dubbo.rpc.ProxyFactory extension = (org.apache.dubbo.rpc.ProxyFactory)scopeModel.getExtensionLoader(org.apache.dubbo.rpc.ProxyFactory.class).getExtension(extName);
//        return extension.getInvoker(arg0, arg1, arg2);
//    }
//}
