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
public final class ExtendedDefaultDataSource implements ec3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private ec3 assetDataSource;
    private final ec3 baseDataSource;
    private ec3 contentDataSource;
    private final Context context;
    private ec3 dataSchemeDataSource;
    private ec3 dataSource;
    private ec3 encryptedFileDataSource;
    private ec3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private ec3 rawResourceDataSource;
    private ec3 rtmpDataSource;
    private ul4 streamLoadOperation;
    private final List<w6e> transferListeners;

    public ExtendedDefaultDataSource(Context context, ec3 ec3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        ec3Var.getClass();
        this.baseDataSource = ec3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(ec3 ec3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            ec3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private ec3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            iz izVar = new iz(this.context);
            this.assetDataSource = izVar;
            addListenersToDataSource(izVar);
        }
        return this.assetDataSource;
    }

    private ec3 getContentDataSource() {
        if (this.contentDataSource == null) {
            j03 j03Var = new j03(this.context);
            this.contentDataSource = j03Var;
            addListenersToDataSource(j03Var);
        }
        return this.contentDataSource;
    }

    private ec3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            ji0 ji0Var = new ji0(false);
            this.dataSchemeDataSource = ji0Var;
            addListenersToDataSource(ji0Var);
        }
        return this.dataSchemeDataSource;
    }

    private ec3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private ec3 getFileDataSource() {
        if (this.fileDataSource == null) {
            ji0 ji0Var = new ji0(false);
            this.fileDataSource = ji0Var;
            addListenersToDataSource(ji0Var);
        }
        return this.fileDataSource;
    }

    private ec3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            nk9 nk9Var = new nk9(this.context);
            this.rawResourceDataSource = nk9Var;
            addListenersToDataSource(nk9Var);
        }
        return this.rawResourceDataSource;
    }

    private ec3 getRtmpDataSource() {
        ec3 ec3Var = this.rtmpDataSource;
        if (ec3Var == null) {
            try {
                ec3 ec3Var2 = (ec3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = ec3Var2;
                addListenersToDataSource(ec3Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                zwd.h("Error instantiating RTMP extension", e);
                return null;
            }
            ec3 ec3Var3 = this.rtmpDataSource;
            if (ec3Var3 == null) {
                ec3 ec3Var4 = this.baseDataSource;
                this.rtmpDataSource = ec3Var4;
                return ec3Var4;
            }
            return ec3Var3;
        }
        return ec3Var;
    }

    private ec3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            ul4 ul4Var = new ul4();
            this.streamLoadOperation = ul4Var;
            addListenersToDataSource(ul4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(ec3 ec3Var, w6e w6eVar) {
        if (ec3Var != null) {
            ec3Var.addTransferListener(w6eVar);
        }
    }

    @Override
    public void addTransferListener(w6e w6eVar) {
        this.baseDataSource.addTransferListener(w6eVar);
        this.transferListeners.add(w6eVar);
        maybeAddListenerToDataSource(this.fileDataSource, w6eVar);
        maybeAddListenerToDataSource(this.assetDataSource, w6eVar);
        maybeAddListenerToDataSource(this.contentDataSource, w6eVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, w6eVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, w6eVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, w6eVar);
    }

    @Override
    public void close() {
        ec3 ec3Var = this.dataSource;
        if (ec3Var != null) {
            try {
                ec3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        ec3 ec3Var = this.dataSource;
        if (ec3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return ec3Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        ec3 ec3Var = this.dataSource;
        if (ec3Var == null) {
            return null;
        }
        return ec3Var.getUri();
    }

    @Override
    public long open(kc3 kc3Var) {
        boolean z;
        ec3 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        Uri uri = kc3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(kc3Var.a.toString().substring(8)));
            jc3 a = kc3Var.a();
            a.a = uri;
            kc3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ghe.a;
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
        return fileDataSource.open(kc3Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        ec3 ec3Var = this.dataSource;
        ec3Var.getClass();
        return ec3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new bh3(str, i, i2, z, new us4((byte) 5)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, w6e w6eVar, ec3 ec3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, ec3Var, longSparseArray);
        if (w6eVar != null) {
            this.transferListeners.add(w6eVar);
            ec3Var.addTransferListener(w6eVar);
        }
    }
}
