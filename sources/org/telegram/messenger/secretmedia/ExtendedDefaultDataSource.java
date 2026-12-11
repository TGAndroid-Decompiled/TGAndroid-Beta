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
public final class ExtendedDefaultDataSource implements o93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private o93 assetDataSource;
    private final o93 baseDataSource;
    private o93 contentDataSource;
    private final Context context;
    private o93 dataSchemeDataSource;
    private o93 dataSource;
    private o93 encryptedFileDataSource;
    private o93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private o93 rawResourceDataSource;
    private o93 rtmpDataSource;
    private rg4 streamLoadOperation;
    private final List<bbc> transferListeners;

    public ExtendedDefaultDataSource(Context context, o93 o93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        o93Var.getClass();
        this.baseDataSource = o93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(o93 o93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            o93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private o93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            hy hyVar = new hy(this.context);
            this.assetDataSource = hyVar;
            addListenersToDataSource(hyVar);
        }
        return this.assetDataSource;
    }

    private o93 getContentDataSource() {
        if (this.contentDataSource == null) {
            xx2 xx2Var = new xx2(this.context);
            this.contentDataSource = xx2Var;
            addListenersToDataSource(xx2Var);
        }
        return this.contentDataSource;
    }

    private o93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.dataSchemeDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.dataSchemeDataSource;
    }

    private o93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private o93 getFileDataSource() {
        if (this.fileDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.fileDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.fileDataSource;
    }

    private o93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            va9 va9Var = new va9(this.context);
            this.rawResourceDataSource = va9Var;
            addListenersToDataSource(va9Var);
        }
        return this.rawResourceDataSource;
    }

    private o93 getRtmpDataSource() {
        o93 o93Var = this.rtmpDataSource;
        if (o93Var == null) {
            try {
                o93 o93Var2 = (o93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = o93Var2;
                addListenersToDataSource(o93Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                odc.g("Error instantiating RTMP extension", e);
                return null;
            }
            o93 o93Var3 = this.rtmpDataSource;
            if (o93Var3 == null) {
                o93 o93Var4 = this.baseDataSource;
                this.rtmpDataSource = o93Var4;
                return o93Var4;
            }
            return o93Var3;
        }
        return o93Var;
    }

    private o93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            rg4 rg4Var = new rg4();
            this.streamLoadOperation = rg4Var;
            addListenersToDataSource(rg4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(o93 o93Var, bbc bbcVar) {
        if (o93Var != null) {
            o93Var.addTransferListener(bbcVar);
        }
    }

    @Override
    public void addTransferListener(bbc bbcVar) {
        this.baseDataSource.addTransferListener(bbcVar);
        this.transferListeners.add(bbcVar);
        maybeAddListenerToDataSource(this.fileDataSource, bbcVar);
        maybeAddListenerToDataSource(this.assetDataSource, bbcVar);
        maybeAddListenerToDataSource(this.contentDataSource, bbcVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, bbcVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, bbcVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, bbcVar);
    }

    @Override
    public void close() {
        o93 o93Var = this.dataSource;
        if (o93Var != null) {
            try {
                o93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        o93 o93Var = this.dataSource;
        if (o93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return o93Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        o93 o93Var = this.dataSource;
        if (o93Var == null) {
            return null;
        }
        return o93Var.getUri();
    }

    @Override
    public long open(u93 u93Var) {
        boolean z;
        o93 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        Uri uri = u93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(u93Var.a.toString().substring(8)));
            t93 a = u93Var.a();
            a.a = uri;
            u93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = nkc.a;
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
        return fileDataSource.open(u93Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        o93 o93Var = this.dataSource;
        o93Var.getClass();
        return o93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new xd3(str, i, i2, z, new it4((byte) 3)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, bbc bbcVar, o93 o93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, o93Var, longSparseArray);
        if (bbcVar != null) {
            this.transferListeners.add(bbcVar);
            o93Var.addTransferListener(bbcVar);
        }
    }
}
