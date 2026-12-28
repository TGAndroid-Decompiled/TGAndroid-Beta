package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class ExtendedDefaultDataSource implements h93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private h93 assetDataSource;
    private final h93 baseDataSource;
    private h93 contentDataSource;
    private final Context context;
    private h93 dataSchemeDataSource;
    private h93 dataSource;
    private h93 encryptedFileDataSource;
    private h93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private h93 rawResourceDataSource;
    private h93 rtmpDataSource;
    private bi4 streamLoadOperation;
    private final List<yxe> transferListeners;

    public ExtendedDefaultDataSource(Context context, h93 h93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        h93Var.getClass();
        this.baseDataSource = h93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(h93 h93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            h93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private h93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            ty tyVar = new ty(this.context);
            this.assetDataSource = tyVar;
            addListenersToDataSource(tyVar);
        }
        return this.assetDataSource;
    }

    private h93 getContentDataSource() {
        if (this.contentDataSource == null) {
            px2 px2Var = new px2(this.context);
            this.contentDataSource = px2Var;
            addListenersToDataSource(px2Var);
        }
        return this.contentDataSource;
    }

    private h93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            qh0 qh0Var = new qh0(false);
            this.dataSchemeDataSource = qh0Var;
            addListenersToDataSource(qh0Var);
        }
        return this.dataSchemeDataSource;
    }

    private h93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private h93 getFileDataSource() {
        if (this.fileDataSource == null) {
            qh0 qh0Var = new qh0(false);
            this.fileDataSource = qh0Var;
            addListenersToDataSource(qh0Var);
        }
        return this.fileDataSource;
    }

    private h93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            mb9 mb9Var = new mb9(this.context);
            this.rawResourceDataSource = mb9Var;
            addListenersToDataSource(mb9Var);
        }
        return this.rawResourceDataSource;
    }

    private h93 getRtmpDataSource() {
        h93 h93Var = this.rtmpDataSource;
        if (h93Var == null) {
            try {
                h93 h93Var2 = (h93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = h93Var2;
                addListenersToDataSource(h93Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                wte.i("Error instantiating RTMP extension", e);
                return null;
            }
            h93 h93Var3 = this.rtmpDataSource;
            if (h93Var3 == null) {
                h93 h93Var4 = this.baseDataSource;
                this.rtmpDataSource = h93Var4;
                return h93Var4;
            }
            return h93Var3;
        }
        return h93Var;
    }

    private h93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            bi4 bi4Var = new bi4();
            this.streamLoadOperation = bi4Var;
            addListenersToDataSource(bi4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(h93 h93Var, yxe yxeVar) {
        if (h93Var != null) {
            h93Var.addTransferListener(yxeVar);
        }
    }

    @Override
    public void addTransferListener(yxe yxeVar) {
        this.baseDataSource.addTransferListener(yxeVar);
        this.transferListeners.add(yxeVar);
        maybeAddListenerToDataSource(this.fileDataSource, yxeVar);
        maybeAddListenerToDataSource(this.assetDataSource, yxeVar);
        maybeAddListenerToDataSource(this.contentDataSource, yxeVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, yxeVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, yxeVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, yxeVar);
    }

    @Override
    public void close() {
        h93 h93Var = this.dataSource;
        if (h93Var != null) {
            try {
                h93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        h93 h93Var = this.dataSource;
        if (h93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return h93Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        h93 h93Var = this.dataSource;
        if (h93Var == null) {
            return null;
        }
        return h93Var.getUri();
    }

    @Override
    public long open(n93 n93Var) {
        boolean z;
        h93 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        Uri uri = n93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(n93Var.a.toString().substring(8)));
            m93 a = n93Var.a();
            a.a = uri;
            n93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = t7f.a;
        String scheme2 = uri.getScheme();
        if (!TextUtils.isEmpty(scheme2) && !Objects.equals(scheme2, "file")) {
            if ("tg".equals(scheme)) {
                fileDataSource = getStreamDataSource();
                this.dataSource = fileDataSource;
            } else if ("asset".equals(scheme)) {
                fileDataSource = getAssetDataSource();
                this.dataSource = fileDataSource;
            } else if ("content".equals(scheme)) {
                fileDataSource = getContentDataSource();
                this.dataSource = fileDataSource;
            } else if ("rtmp".equals(scheme)) {
                fileDataSource = getRtmpDataSource();
                this.dataSource = fileDataSource;
            } else if ("data".equals(scheme)) {
                fileDataSource = getDataSchemeDataSource();
                this.dataSource = fileDataSource;
            } else if ("rawresource".equals(scheme)) {
                fileDataSource = getRawResourceDataSource();
                this.dataSource = fileDataSource;
            } else {
                fileDataSource = this.baseDataSource;
                this.dataSource = fileDataSource;
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                fileDataSource = getAssetDataSource();
                this.dataSource = fileDataSource;
            } else if (uri.getPath().endsWith(".enc")) {
                fileDataSource = getEncryptedFileDataSource();
                this.dataSource = fileDataSource;
            } else {
                fileDataSource = getFileDataSource();
                this.dataSource = fileDataSource;
            }
        }
        return fileDataSource.open(n93Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        h93 h93Var = this.dataSource;
        h93Var.getClass();
        return h93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new ge3(str, i, i2, z, new jf4((byte) 8)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, yxe yxeVar, h93 h93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, h93Var, longSparseArray);
        if (yxeVar != null) {
            this.transferListeners.add(yxeVar);
            h93Var.addTransferListener(yxeVar);
        }
    }
}
