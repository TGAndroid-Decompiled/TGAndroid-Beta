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
public final class ExtendedDefaultDataSource implements kc3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private kc3 assetDataSource;
    private final kc3 baseDataSource;
    private kc3 contentDataSource;
    private final Context context;
    private kc3 dataSchemeDataSource;
    private kc3 dataSource;
    private kc3 encryptedFileDataSource;
    private kc3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private kc3 rawResourceDataSource;
    private kc3 rtmpDataSource;
    private zl4 streamLoadOperation;
    private final List<kmc> transferListeners;

    public ExtendedDefaultDataSource(Context context, kc3 kc3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        kc3Var.getClass();
        this.baseDataSource = kc3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(kc3 kc3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            kc3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private kc3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            kz kzVar = new kz(this.context);
            this.assetDataSource = kzVar;
            addListenersToDataSource(kzVar);
        }
        return this.assetDataSource;
    }

    private kc3 getContentDataSource() {
        if (this.contentDataSource == null) {
            p03 p03Var = new p03(this.context);
            this.contentDataSource = p03Var;
            addListenersToDataSource(p03Var);
        }
        return this.contentDataSource;
    }

    private kc3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            mi0 mi0Var = new mi0(false);
            this.dataSchemeDataSource = mi0Var;
            addListenersToDataSource(mi0Var);
        }
        return this.dataSchemeDataSource;
    }

    private kc3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private kc3 getFileDataSource() {
        if (this.fileDataSource == null) {
            mi0 mi0Var = new mi0(false);
            this.fileDataSource = mi0Var;
            addListenersToDataSource(mi0Var);
        }
        return this.fileDataSource;
    }

    private kc3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            sj9 sj9Var = new sj9(this.context);
            this.rawResourceDataSource = sj9Var;
            addListenersToDataSource(sj9Var);
        }
        return this.rawResourceDataSource;
    }

    private kc3 getRtmpDataSource() {
        kc3 kc3Var = this.rtmpDataSource;
        if (kc3Var == null) {
            try {
                kc3 kc3Var2 = (kc3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = kc3Var2;
                addListenersToDataSource(kc3Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                qac.h("Error instantiating RTMP extension", e);
                return null;
            }
            kc3 kc3Var3 = this.rtmpDataSource;
            if (kc3Var3 == null) {
                kc3 kc3Var4 = this.baseDataSource;
                this.rtmpDataSource = kc3Var4;
                return kc3Var4;
            }
            return kc3Var3;
        }
        return kc3Var;
    }

    private kc3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            zl4 zl4Var = new zl4();
            this.streamLoadOperation = zl4Var;
            addListenersToDataSource(zl4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(kc3 kc3Var, kmc kmcVar) {
        if (kc3Var != null) {
            kc3Var.addTransferListener(kmcVar);
        }
    }

    @Override
    public void addTransferListener(kmc kmcVar) {
        this.baseDataSource.addTransferListener(kmcVar);
        this.transferListeners.add(kmcVar);
        maybeAddListenerToDataSource(this.fileDataSource, kmcVar);
        maybeAddListenerToDataSource(this.assetDataSource, kmcVar);
        maybeAddListenerToDataSource(this.contentDataSource, kmcVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, kmcVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, kmcVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, kmcVar);
    }

    @Override
    public void close() {
        kc3 kc3Var = this.dataSource;
        if (kc3Var != null) {
            try {
                kc3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        kc3 kc3Var = this.dataSource;
        if (kc3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return kc3Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        kc3 kc3Var = this.dataSource;
        if (kc3Var == null) {
            return null;
        }
        return kc3Var.getUri();
    }

    @Override
    public long open(qc3 qc3Var) {
        boolean z;
        kc3 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        Uri uri = qc3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(qc3Var.a.toString().substring(8)));
            pc3 a = qc3Var.a();
            a.a = uri;
            qc3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = swc.a;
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
        return fileDataSource.open(qc3Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        kc3 kc3Var = this.dataSource;
        kc3Var.getClass();
        return kc3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new hh3(str, i, i2, z, new at4((byte) 5)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, kmc kmcVar, kc3 kc3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, kc3Var, longSparseArray);
        if (kmcVar != null) {
            this.transferListeners.add(kmcVar);
            kc3Var.addTransferListener(kmcVar);
        }
    }
}
