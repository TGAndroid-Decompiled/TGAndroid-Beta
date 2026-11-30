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
public final class ExtendedDefaultDataSource implements q73 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private q73 assetDataSource;
    private final q73 baseDataSource;
    private q73 contentDataSource;
    private final Context context;
    private q73 dataSchemeDataSource;
    private q73 dataSource;
    private q73 encryptedFileDataSource;
    private q73 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private q73 rawResourceDataSource;
    private q73 rtmpDataSource;
    private de4 streamLoadOperation;
    private final List<m5c> transferListeners;

    public ExtendedDefaultDataSource(Context context, q73 q73Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        q73Var.getClass();
        this.baseDataSource = q73Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(q73 q73Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            q73Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private q73 getAssetDataSource() {
        if (this.assetDataSource == null) {
            kx kxVar = new kx(this.context);
            this.assetDataSource = kxVar;
            addListenersToDataSource(kxVar);
        }
        return this.assetDataSource;
    }

    private q73 getContentDataSource() {
        if (this.contentDataSource == null) {
            cw2 cw2Var = new cw2(this.context);
            this.contentDataSource = cw2Var;
            addListenersToDataSource(cw2Var);
        }
        return this.contentDataSource;
    }

    private q73 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            sf0 sf0Var = new sf0(false);
            this.dataSchemeDataSource = sf0Var;
            addListenersToDataSource(sf0Var);
        }
        return this.dataSchemeDataSource;
    }

    private q73 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private q73 getFileDataSource() {
        if (this.fileDataSource == null) {
            sf0 sf0Var = new sf0(false);
            this.fileDataSource = sf0Var;
            addListenersToDataSource(sf0Var);
        }
        return this.fileDataSource;
    }

    private q73 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            f59 f59Var = new f59(this.context);
            this.rawResourceDataSource = f59Var;
            addListenersToDataSource(f59Var);
        }
        return this.rawResourceDataSource;
    }

    private q73 getRtmpDataSource() {
        q73 q73Var = this.rtmpDataSource;
        if (q73Var == null) {
            try {
                q73 q73Var2 = (q73) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = q73Var2;
                addListenersToDataSource(q73Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                wtb.j("Error instantiating RTMP extension", e);
                return null;
            }
            q73 q73Var3 = this.rtmpDataSource;
            if (q73Var3 == null) {
                q73 q73Var4 = this.baseDataSource;
                this.rtmpDataSource = q73Var4;
                return q73Var4;
            }
            return q73Var3;
        }
        return q73Var;
    }

    private q73 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            de4 de4Var = new de4();
            this.streamLoadOperation = de4Var;
            addListenersToDataSource(de4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(q73 q73Var, m5c m5cVar) {
        if (q73Var != null) {
            q73Var.addTransferListener(m5cVar);
        }
    }

    @Override
    public void addTransferListener(m5c m5cVar) {
        this.baseDataSource.addTransferListener(m5cVar);
        this.transferListeners.add(m5cVar);
        maybeAddListenerToDataSource(this.fileDataSource, m5cVar);
        maybeAddListenerToDataSource(this.assetDataSource, m5cVar);
        maybeAddListenerToDataSource(this.contentDataSource, m5cVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, m5cVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, m5cVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, m5cVar);
    }

    @Override
    public void close() {
        q73 q73Var = this.dataSource;
        if (q73Var != null) {
            try {
                q73Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        q73 q73Var = this.dataSource;
        if (q73Var == null) {
            return Collections.EMPTY_MAP;
        }
        return q73Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        q73 q73Var = this.dataSource;
        if (q73Var == null) {
            return null;
        }
        return q73Var.getUri();
    }

    @Override
    public long open(w73 w73Var) {
        boolean z;
        q73 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        Uri uri = w73Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(w73Var.a.toString().substring(8)));
            v73 a = w73Var.a();
            a.a = uri;
            w73Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = xec.a;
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
        return fileDataSource.open(w73Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        q73 q73Var = this.dataSource;
        q73Var.getClass();
        return q73Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new yb3(str, i, i2, z, new rn4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, m5c m5cVar, q73 q73Var, LongSparseArray<Uri> longSparseArray) {
        this(context, q73Var, longSparseArray);
        if (m5cVar != null) {
            this.transferListeners.add(m5cVar);
            q73Var.addTransferListener(m5cVar);
        }
    }
}
