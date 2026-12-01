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
public final class ExtendedDefaultDataSource implements n83 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private n83 assetDataSource;
    private final n83 baseDataSource;
    private n83 contentDataSource;
    private final Context context;
    private n83 dataSchemeDataSource;
    private n83 dataSource;
    private n83 encryptedFileDataSource;
    private n83 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private n83 rawResourceDataSource;
    private n83 rtmpDataSource;
    private ef4 streamLoadOperation;
    private final List<v7c> transferListeners;

    public ExtendedDefaultDataSource(Context context, n83 n83Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        n83Var.getClass();
        this.baseDataSource = n83Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(n83 n83Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            n83Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private n83 getAssetDataSource() {
        if (this.assetDataSource == null) {
            jx jxVar = new jx(this.context);
            this.assetDataSource = jxVar;
            addListenersToDataSource(jxVar);
        }
        return this.assetDataSource;
    }

    private n83 getContentDataSource() {
        if (this.contentDataSource == null) {
            xw2 xw2Var = new xw2(this.context);
            this.contentDataSource = xw2Var;
            addListenersToDataSource(xw2Var);
        }
        return this.contentDataSource;
    }

    private n83 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            cg0 cg0Var = new cg0(false);
            this.dataSchemeDataSource = cg0Var;
            addListenersToDataSource(cg0Var);
        }
        return this.dataSchemeDataSource;
    }

    private n83 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private n83 getFileDataSource() {
        if (this.fileDataSource == null) {
            cg0 cg0Var = new cg0(false);
            this.fileDataSource = cg0Var;
            addListenersToDataSource(cg0Var);
        }
        return this.fileDataSource;
    }

    private n83 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            k79 k79Var = new k79(this.context);
            this.rawResourceDataSource = k79Var;
            addListenersToDataSource(k79Var);
        }
        return this.rawResourceDataSource;
    }

    private n83 getRtmpDataSource() {
        n83 n83Var = this.rtmpDataSource;
        if (n83Var == null) {
            try {
                n83 n83Var2 = (n83) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = n83Var2;
                addListenersToDataSource(n83Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                hic.g("Error instantiating RTMP extension", e);
                return null;
            }
            n83 n83Var3 = this.rtmpDataSource;
            if (n83Var3 == null) {
                n83 n83Var4 = this.baseDataSource;
                this.rtmpDataSource = n83Var4;
                return n83Var4;
            }
            return n83Var3;
        }
        return n83Var;
    }

    private n83 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            ef4 ef4Var = new ef4();
            this.streamLoadOperation = ef4Var;
            addListenersToDataSource(ef4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(n83 n83Var, v7c v7cVar) {
        if (n83Var != null) {
            n83Var.addTransferListener(v7cVar);
        }
    }

    @Override
    public void addTransferListener(v7c v7cVar) {
        this.baseDataSource.addTransferListener(v7cVar);
        this.transferListeners.add(v7cVar);
        maybeAddListenerToDataSource(this.fileDataSource, v7cVar);
        maybeAddListenerToDataSource(this.assetDataSource, v7cVar);
        maybeAddListenerToDataSource(this.contentDataSource, v7cVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, v7cVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, v7cVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, v7cVar);
    }

    @Override
    public void close() {
        n83 n83Var = this.dataSource;
        if (n83Var != null) {
            try {
                n83Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        n83 n83Var = this.dataSource;
        if (n83Var == null) {
            return Collections.EMPTY_MAP;
        }
        return n83Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        n83 n83Var = this.dataSource;
        if (n83Var == null) {
            return null;
        }
        return n83Var.getUri();
    }

    @Override
    public long open(t83 t83Var) {
        boolean z;
        n83 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        u1f.p(z);
        Uri uri = t83Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(t83Var.a.toString().substring(8)));
            s83 a = t83Var.a();
            a.a = uri;
            t83Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ghc.a;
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
        return fileDataSource.open(t83Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        n83 n83Var = this.dataSource;
        n83Var.getClass();
        return n83Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new vc3(str, i, i2, z, new zo4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, v7c v7cVar, n83 n83Var, LongSparseArray<Uri> longSparseArray) {
        this(context, n83Var, longSparseArray);
        if (v7cVar != null) {
            this.transferListeners.add(v7cVar);
            n83Var.addTransferListener(v7cVar);
        }
    }
}
