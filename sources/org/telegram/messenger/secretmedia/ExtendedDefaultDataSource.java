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
public final class ExtendedDefaultDataSource implements t73 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private t73 assetDataSource;
    private final t73 baseDataSource;
    private t73 contentDataSource;
    private final Context context;
    private t73 dataSchemeDataSource;
    private t73 dataSource;
    private t73 encryptedFileDataSource;
    private t73 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private t73 rawResourceDataSource;
    private t73 rtmpDataSource;
    private yf4 streamLoadOperation;
    private final List<l9f> transferListeners;

    public ExtendedDefaultDataSource(Context context, t73 t73Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        t73Var.getClass();
        this.baseDataSource = t73Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(t73 t73Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            t73Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private t73 getAssetDataSource() {
        if (this.assetDataSource == null) {
            py pyVar = new py(this.context);
            this.assetDataSource = pyVar;
            addListenersToDataSource(pyVar);
        }
        return this.assetDataSource;
    }

    private t73 getContentDataSource() {
        if (this.contentDataSource == null) {
            cw2 cw2Var = new cw2(this.context);
            this.contentDataSource = cw2Var;
            addListenersToDataSource(cw2Var);
        }
        return this.contentDataSource;
    }

    private t73 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            kh0 kh0Var = new kh0(false);
            this.dataSchemeDataSource = kh0Var;
            addListenersToDataSource(kh0Var);
        }
        return this.dataSchemeDataSource;
    }

    private t73 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private t73 getFileDataSource() {
        if (this.fileDataSource == null) {
            kh0 kh0Var = new kh0(false);
            this.fileDataSource = kh0Var;
            addListenersToDataSource(kh0Var);
        }
        return this.fileDataSource;
    }

    private t73 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            x79 x79Var = new x79(this.context);
            this.rawResourceDataSource = x79Var;
            addListenersToDataSource(x79Var);
        }
        return this.rawResourceDataSource;
    }

    private t73 getRtmpDataSource() {
        t73 t73Var = this.rtmpDataSource;
        if (t73Var == null) {
            try {
                t73 t73Var2 = (t73) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = t73Var2;
                addListenersToDataSource(t73Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                v8f.h("Error instantiating RTMP extension", e);
                return null;
            }
            t73 t73Var3 = this.rtmpDataSource;
            if (t73Var3 == null) {
                t73 t73Var4 = this.baseDataSource;
                this.rtmpDataSource = t73Var4;
                return t73Var4;
            }
            return t73Var3;
        }
        return t73Var;
    }

    private t73 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            yf4 yf4Var = new yf4();
            this.streamLoadOperation = yf4Var;
            addListenersToDataSource(yf4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(t73 t73Var, l9f l9fVar) {
        if (t73Var != null) {
            t73Var.addTransferListener(l9fVar);
        }
    }

    @Override
    public void addTransferListener(l9f l9fVar) {
        this.baseDataSource.addTransferListener(l9fVar);
        this.transferListeners.add(l9fVar);
        maybeAddListenerToDataSource(this.fileDataSource, l9fVar);
        maybeAddListenerToDataSource(this.assetDataSource, l9fVar);
        maybeAddListenerToDataSource(this.contentDataSource, l9fVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, l9fVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, l9fVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, l9fVar);
    }

    @Override
    public void close() {
        t73 t73Var = this.dataSource;
        if (t73Var != null) {
            try {
                t73Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        t73 t73Var = this.dataSource;
        if (t73Var == null) {
            return Collections.EMPTY_MAP;
        }
        return t73Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        t73 t73Var = this.dataSource;
        if (t73Var == null) {
            return null;
        }
        return t73Var.getUri();
    }

    @Override
    public long open(z73 z73Var) {
        boolean z;
        t73 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        Uri uri = z73Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(z73Var.a.toString().substring(8)));
            y73 a = z73Var.a();
            a.a = uri;
            z73Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = pjf.a;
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
        return fileDataSource.open(z73Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        t73 t73Var = this.dataSource;
        t73Var.getClass();
        return t73Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new qc3(str, i, i2, z, new nw3((byte) 11)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, l9f l9fVar, t73 t73Var, LongSparseArray<Uri> longSparseArray) {
        this(context, t73Var, longSparseArray);
        if (l9fVar != null) {
            this.transferListeners.add(l9fVar);
            t73Var.addTransferListener(l9fVar);
        }
    }
}
