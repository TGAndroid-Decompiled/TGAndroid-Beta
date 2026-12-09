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
public final class ExtendedDefaultDataSource implements q93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private q93 assetDataSource;
    private final q93 baseDataSource;
    private q93 contentDataSource;
    private final Context context;
    private q93 dataSchemeDataSource;
    private q93 dataSource;
    private q93 encryptedFileDataSource;
    private q93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private q93 rawResourceDataSource;
    private q93 rtmpDataSource;
    private sg4 streamLoadOperation;
    private final List<hbc> transferListeners;

    public ExtendedDefaultDataSource(Context context, q93 q93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        q93Var.getClass();
        this.baseDataSource = q93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(q93 q93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            q93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private q93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            iy iyVar = new iy(this.context);
            this.assetDataSource = iyVar;
            addListenersToDataSource(iyVar);
        }
        return this.assetDataSource;
    }

    private q93 getContentDataSource() {
        if (this.contentDataSource == null) {
            ay2 ay2Var = new ay2(this.context);
            this.contentDataSource = ay2Var;
            addListenersToDataSource(ay2Var);
        }
        return this.contentDataSource;
    }

    private q93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.dataSchemeDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.dataSchemeDataSource;
    }

    private q93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private q93 getFileDataSource() {
        if (this.fileDataSource == null) {
            ah0 ah0Var = new ah0(false);
            this.fileDataSource = ah0Var;
            addListenersToDataSource(ah0Var);
        }
        return this.fileDataSource;
    }

    private q93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            eb9 eb9Var = new eb9(this.context);
            this.rawResourceDataSource = eb9Var;
            addListenersToDataSource(eb9Var);
        }
        return this.rawResourceDataSource;
    }

    private q93 getRtmpDataSource() {
        q93 q93Var = this.rtmpDataSource;
        if (q93Var == null) {
            try {
                q93 q93Var2 = (q93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = q93Var2;
                addListenersToDataSource(q93Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                ffc.g("Error instantiating RTMP extension", e);
                return null;
            }
            q93 q93Var3 = this.rtmpDataSource;
            if (q93Var3 == null) {
                q93 q93Var4 = this.baseDataSource;
                this.rtmpDataSource = q93Var4;
                return q93Var4;
            }
            return q93Var3;
        }
        return q93Var;
    }

    private q93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            sg4 sg4Var = new sg4();
            this.streamLoadOperation = sg4Var;
            addListenersToDataSource(sg4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(q93 q93Var, hbc hbcVar) {
        if (q93Var != null) {
            q93Var.addTransferListener(hbcVar);
        }
    }

    @Override
    public void addTransferListener(hbc hbcVar) {
        this.baseDataSource.addTransferListener(hbcVar);
        this.transferListeners.add(hbcVar);
        maybeAddListenerToDataSource(this.fileDataSource, hbcVar);
        maybeAddListenerToDataSource(this.assetDataSource, hbcVar);
        maybeAddListenerToDataSource(this.contentDataSource, hbcVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, hbcVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, hbcVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, hbcVar);
    }

    @Override
    public void close() {
        q93 q93Var = this.dataSource;
        if (q93Var != null) {
            try {
                q93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        q93 q93Var = this.dataSource;
        if (q93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return q93Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        q93 q93Var = this.dataSource;
        if (q93Var == null) {
            return null;
        }
        return q93Var.getUri();
    }

    @Override
    public long open(w93 w93Var) {
        boolean z;
        q93 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        Uri uri = w93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(w93Var.a.toString().substring(8)));
            v93 a = w93Var.a();
            a.a = uri;
            w93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = wkc.a;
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
        return fileDataSource.open(w93Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        q93 q93Var = this.dataSource;
        q93Var.getClass();
        return q93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new zd3(str, i, i2, z, new kt4((byte) 3)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, hbc hbcVar, q93 q93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, q93Var, longSparseArray);
        if (hbcVar != null) {
            this.transferListeners.add(hbcVar);
            q93Var.addTransferListener(hbcVar);
        }
    }
}
