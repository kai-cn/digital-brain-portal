package com.kingroad.brainui.utils;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.Map.Entry;

import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.config.SocketConfig;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@SuppressWarnings({ "rawtypes", "unchecked"})
public class FxHttpClientUtil {
	private static final Logger logger = LoggerFactory.getLogger(HttpClientUtil.class);

	private static final int CONNECT_TIMEOUT = 5000;// 璁剧疆瓒呮椂姣鏁�

	private static final int SOCKET_TIMEOUT = 10000;// 璁剧疆浼犺緭姣鏁�

	private static final int REQUESTCONNECT_TIMEOUT = 3000;// 鑾峰彇璇锋眰瓒呮椂姣鏁�

	private static final int CONNECT_TOTAL = 2000;// 鏈�澶ц繛鎺ユ暟

	private static final int CONNECT_ROUTE = 2000;// 璁剧疆姣忎釜璺敱鐨勫熀纭�杩炴帴鏁�

	private static final int VALIDATE_TIME = 30000;// 璁剧疆閲嶇敤杩炴帴鏃堕棿

	private static final String RESPONSE_CONTENT = "閫氫俊澶辫触";

	private static PoolingHttpClientConnectionManager manager = null;

	private static CloseableHttpClient client = null;

	static {
		ConnectionSocketFactory csf = PlainConnectionSocketFactory.getSocketFactory();
		LayeredConnectionSocketFactory lsf = createSSLConnSocketFactory();
		Registry registry = RegistryBuilder.create().register("http", csf).register("https", lsf).build();
		manager = new PoolingHttpClientConnectionManager(registry);
		manager.setMaxTotal(CONNECT_TOTAL);
		manager.setDefaultMaxPerRoute(CONNECT_ROUTE);
		manager.setValidateAfterInactivity(VALIDATE_TIME);
		SocketConfig config = SocketConfig.custom().setSoTimeout(SOCKET_TIMEOUT).build();
		manager.setDefaultSocketConfig(config);
		RequestConfig requestConf = RequestConfig.custom().setConnectTimeout(CONNECT_TIMEOUT)
				.setConnectionRequestTimeout(REQUESTCONNECT_TIMEOUT).setSocketTimeout(SOCKET_TIMEOUT).build();
		client = HttpClients.custom().setConnectionManager(manager).setDefaultRequestConfig(requestConf)
				.setRetryHandler((exception, executionCount, context) -> {
					if (executionCount >= 3)
						return false;
					if (exception instanceof NoHttpResponseException)// 濡傛灉鏈嶅姟鍣ㄦ柇鎺変簡杩炴帴閭ｄ箞閲嶈瘯
						return true;
					if (exception instanceof SSLHandshakeException)// 涓嶉噸璇曟彙鎵嬪紓甯�
						return false;
					if (exception instanceof InterruptedIOException)// IO浼犺緭涓柇閲嶈瘯
						return true;
					if (exception instanceof UnknownHostException)// 鏈煡鏈嶅姟鍣�
						return false;
					if (exception instanceof ConnectTimeoutException)// 瓒呮椂灏遍噸璇�
						return true;
					if (exception instanceof SSLException)
						return false;

					HttpClientContext cliContext = HttpClientContext.adapt(context);
					HttpRequest request = cliContext.getRequest();
					if (!(request instanceof HttpEntityEnclosingRequest))
						return true;
					return false;
				}).build();
		if (manager != null && manager.getTotalStats() != null)
			logger.info("瀹㈡埛姹犵姸鎬侊細" + manager.getTotalStats().toString());
	}

	private static SSLConnectionSocketFactory createSSLConnSocketFactory() {
		SSLConnectionSocketFactory sslsf = null;
		try {
			SSLContextBuilder builder = new SSLContextBuilder();
			builder.loadTrustMaterial(null, new TrustStrategy(){
				@Override
				public boolean isTrusted(X509Certificate[] chain, String authType)
						throws java.security.cert.CertificateException {
					return true;
				}
			});
			sslsf = new SSLConnectionSocketFactory(builder.build(), new String[]{"SSLv2Hello", "SSLv3", "TLSv1", "TLSv1.2"}, null, NoopHostnameVerifier.INSTANCE);
		} catch (NoSuchAlgorithmException | KeyStoreException e) {
			logger.error("SSL涓婁笅鏂囧垱寤哄け璐ワ紝鐢变簬" + e.getLocalizedMessage());
			e.printStackTrace();
		} catch (KeyManagementException e) {
			logger.error("SSL涓婁笅鏂囧垱寤哄け璐ワ紝鐢变簬" + e.getLocalizedMessage());
			e.printStackTrace();
		}
		return sslsf;
	}

	private static String res(HttpRequestBase method) {
		HttpClientContext context = HttpClientContext.create();
		CloseableHttpResponse response = null;
		String content = RESPONSE_CONTENT;
		try {
			response = client.execute(method, context);// 鎵цGET/POST璇锋眰
			HttpEntity entity = response.getEntity();// 鑾峰彇鍝嶅簲瀹炰綋
			if (entity != null) {
				content = EntityUtils.toString(entity, "utf-8");
				EntityUtils.consume(entity);
			}
		} catch (ConnectTimeoutException cte) {
			logger.error("璇锋眰杩炴帴瓒呮椂锛岀敱浜� " + cte.getLocalizedMessage());
			cte.printStackTrace();
		} catch (SocketTimeoutException ste) {
			logger.error("璇锋眰閫氫俊瓒呮椂锛岀敱浜� " + ste.getLocalizedMessage());
			ste.printStackTrace();
		} catch (ClientProtocolException cpe) {
			logger.error("鍗忚閿欒锛堟瘮濡傛瀯閫燞ttpGet瀵硅薄鏃朵紶鍏ュ崗璁笉瀵�(灏�'http'鍐欐垚'htp')or鍝嶅簲鍐呭涓嶇鍚堬級锛岀敱浜� " + cpe.getLocalizedMessage());
			cpe.printStackTrace();
		} catch (IOException ie) {
			logger.error("瀹炰綋杞崲寮傚父鎴栬�呯綉缁滃紓甯革紝 鐢变簬 " + ie.getLocalizedMessage());
			ie.printStackTrace();
		} finally {
			try {
				if (response != null) {
					response.close();
				}

			} catch (IOException e) {
				logger.error("鍝嶅簲鍏抽棴寮傚父锛� 鐢变簬 " + e.getLocalizedMessage());
			}

			if (method != null) {
				method.releaseConnection();
			}

		}

		return content;
	}

	public static String get(String url) {
		HttpGet get = new HttpGet(url);
		return res(get);
	}

	public static String get(String url, String cookie) {
		HttpGet get = new HttpGet(url);
		if (!StringUtils.isEmpty(cookie))
			get.addHeader("cookie", cookie);
		return res(get);
	}

	public static byte[] getAsByte(String url) {
		return get(url).getBytes();
	}

	public static String getHeaders(String url, String cookie, String headerName) {
		HttpGet get = new HttpGet(url);
		if (!StringUtils.isEmpty(cookie))
			get.addHeader("cookie", cookie);
		res(get);
		Header[] headers = get.getHeaders(headerName);
		return headers == null ? null : headers.toString();
	}

	public static String getWithRealHeader(String url) {
		HttpGet get = new HttpGet(url);
		get.addHeader("Accept", "text/html,application/xhtml+xml,application/xml;");
		get.addHeader("Accept-Language", "zh-cn");
		get.addHeader("User-Agent",
				"Mozilla/5.0 (Windows; U; Windows NT 5.1; zh-CN; rv:1.9.0.3) Gecko/2008092417 Firefox/3.0.3");
		get.addHeader("Keep-Alive", "300");
		get.addHeader("Connection", "Keep-Alive");
		get.addHeader("Cache-Control", "no-cache");
		return res(get);
	}

	public static String post(String url, Map<String, String> param, String cookie) {
		HttpPost post = new HttpPost(url);
		param.keySet().stream().forEach(key -> {
			String value = param.get(key);
			if (value != null)
				post.addHeader(key, value);
		});
		if (!StringUtils.isEmpty(cookie))
			post.addHeader("cookie", cookie);
		return res(post);
	}

	public static String post(String url, String data) {
		HttpPost post = new HttpPost(url);
		if (!StringUtils.isEmpty(data))
			post.addHeader("Content-Type", "application/json");
		post.setEntity(new StringEntity(data, ContentType.APPLICATION_JSON));
		return res(post);
	}
	
	public static String post(String url, String data, String cookie, Map<String, String> headers) {
		HttpPost post = new HttpPost(url);
		if (!StringUtils.isEmpty(data))
			post.addHeader("Content-Type", "application/json");
		if (!StringUtils.isEmpty(cookie))
			post.addHeader("cookie", cookie);
		if(headers != null && !headers.isEmpty()) {
			for(Entry<String, String> entry : headers.entrySet()) {
				post.addHeader(entry.getKey(), entry.getValue());
			}
		}
		post.setEntity(new StringEntity(data, ContentType.APPLICATION_JSON));

		return res(post);
	}

	public static String post(String url, Map<String, String> param, String cookie, Map<String, String> headers) {
		HttpPost post = new HttpPost(url);
		String reqEntity = "";
		for (Entry<String, String> entry : param.entrySet()) {
			post.addHeader(entry.getKey(), entry.getValue());
			try {
				reqEntity += entry.getKey() + "=" + URLEncoder.encode(entry.getValue(), "utf-8") + "&";
			} catch (UnsupportedEncodingException e) {
				logger.error("璇锋眰瀹炰綋杞崲寮傚父锛屼笉鏀寔鐨勫瓧绗﹂泦锛岀敱浜� " + e.getLocalizedMessage());
				e.printStackTrace();
			}
		}

		try {
			post.setEntity(new StringEntity(reqEntity));
		} catch (UnsupportedEncodingException e) {
			logger.error("璇锋眰璁剧疆瀹炰綋寮傚父锛屼笉鏀寔鐨勫瓧绗﹂泦锛� 鐢变簬 " + e.getLocalizedMessage());
			e.printStackTrace();
		}
		
		if (!StringUtils.isEmpty(cookie))
			post.addHeader("cookie", cookie);
		
		if(headers != null && !headers.isEmpty()) {
			for(Entry<String, String> entry : headers.entrySet()) {
				post.addHeader(entry.getKey(), entry.getValue());
			}
		}

		return res(post);
	}
}
