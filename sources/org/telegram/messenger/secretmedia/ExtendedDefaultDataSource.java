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
public final class ExtendedDefaultDataSource implements ca3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private ca3 assetDataSource;
    private final ca3 baseDataSource;
    private ca3 contentDataSource;
    private final Context context;
    private ca3 dataSchemeDataSource;
    private ca3 dataSource;
    private ca3 encryptedFileDataSource;
    private ca3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private ca3 rawResourceDataSource;
    private ca3 rtmpDataSource;
    private fh4 streamLoadOperation;
    private final List<ucc> transferListeners;

    public ExtendedDefaultDataSource(Context context, ca3 ca3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        ca3Var.getClass();
        this.baseDataSource = ca3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(ca3 ca3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            ca3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private ca3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            iy iyVar = new iy(this.context);
            this.assetDataSource = iyVar;
            addListenersToDataSource(iyVar);
        }
        return this.assetDataSource;
    }

    private ca3 getContentDataSource() {
        if (this.contentDataSource == null) {
            jy2 jy2Var = new jy2(this.context);
            this.contentDataSource = jy2Var;
            addListenersToDataSource(jy2Var);
        }
        return this.contentDataSource;
    }

    private ca3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.dataSchemeDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.dataSchemeDataSource;
    }

    private ca3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private ca3 getFileDataSource() {
        if (this.fileDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.fileDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.fileDataSource;
    }

    private ca3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            wb9 wb9Var = new wb9(this.context);
            this.rawResourceDataSource = wb9Var;
            addListenersToDataSource(wb9Var);
        }
        return this.rawResourceDataSource;
    }

    private ca3 getRtmpDataSource() {
        ca3 ca3Var = this.rtmpDataSource;
        if (ca3Var == null) {
            try {
                ca3 ca3Var2 = (ca3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = ca3Var2;
                addListenersToDataSource(ca3Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                gfc.h("Error instantiating RTMP extension", e);
                return null;
            }
            ca3 ca3Var3 = this.rtmpDataSource;
            if (ca3Var3 == null) {
                ca3 ca3Var4 = this.baseDataSource;
                this.rtmpDataSource = ca3Var4;
                return ca3Var4;
            }
            return ca3Var3;
        }
        return ca3Var;
    }

    private ca3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            fh4 fh4Var = new fh4();
            this.streamLoadOperation = fh4Var;
            addListenersToDataSource(fh4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(ca3 ca3Var, ucc uccVar) {
        if (ca3Var != null) {
            ca3Var.addTransferListener(uccVar);
        }
    }

    @Override
    public void addTransferListener(ucc uccVar) {
        this.baseDataSource.addTransferListener(uccVar);
        this.transferListeners.add(uccVar);
        maybeAddListenerToDataSource(this.fileDataSource, uccVar);
        maybeAddListenerToDataSource(this.assetDataSource, uccVar);
        maybeAddListenerToDataSource(this.contentDataSource, uccVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, uccVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, uccVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, uccVar);
    }

    @Override
    public void close() {
        ca3 ca3Var = this.dataSource;
        if (ca3Var != null) {
            try {
                ca3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        ca3 ca3Var = this.dataSource;
        if (ca3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return ca3Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        ca3 ca3Var = this.dataSource;
        if (ca3Var == null) {
            return null;
        }
        return ca3Var.getUri();
    }

    @Override
    public long open(ia3 ia3Var) {
        boolean z;
        ca3 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        Uri uri = ia3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(ia3Var.a.toString().substring(8)));
            ha3 a = ia3Var.a();
            a.a = uri;
            ia3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = gmc.a;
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
        return fileDataSource.open(ia3Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        ca3 ca3Var = this.dataSource;
        ca3Var.getClass();
        return ca3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new le3(str, i, i2, z, new vt4((byte) 3)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, ucc uccVar, ca3 ca3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, ca3Var, longSparseArray);
        if (uccVar != null) {
            this.transferListeners.add(uccVar);
            ca3Var.addTransferListener(uccVar);
        }
    }
}
