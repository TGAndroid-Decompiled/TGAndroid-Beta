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
public final class ExtendedDefaultDataSource implements ib3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private ib3 assetDataSource;
    private final ib3 baseDataSource;
    private ib3 contentDataSource;
    private final Context context;
    private ib3 dataSchemeDataSource;
    private ib3 dataSource;
    private ib3 encryptedFileDataSource;
    private ib3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private ib3 rawResourceDataSource;
    private ib3 rtmpDataSource;
    private xk4 streamLoadOperation;
    private final List<olc> transferListeners;

    public ExtendedDefaultDataSource(Context context, ib3 ib3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        ib3Var.getClass();
        this.baseDataSource = ib3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(ib3 ib3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            ib3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private ib3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            ky kyVar = new ky(this.context);
            this.assetDataSource = kyVar;
            addListenersToDataSource(kyVar);
        }
        return this.assetDataSource;
    }

    private ib3 getContentDataSource() {
        if (this.contentDataSource == null) {
            pz2 pz2Var = new pz2(this.context);
            this.contentDataSource = pz2Var;
            addListenersToDataSource(pz2Var);
        }
        return this.contentDataSource;
    }

    private ib3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            lh0 lh0Var = new lh0(false);
            this.dataSchemeDataSource = lh0Var;
            addListenersToDataSource(lh0Var);
        }
        return this.dataSchemeDataSource;
    }

    private ib3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private ib3 getFileDataSource() {
        if (this.fileDataSource == null) {
            lh0 lh0Var = new lh0(false);
            this.fileDataSource = lh0Var;
            addListenersToDataSource(lh0Var);
        }
        return this.fileDataSource;
    }

    private ib3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            yi9 yi9Var = new yi9(this.context);
            this.rawResourceDataSource = yi9Var;
            addListenersToDataSource(yi9Var);
        }
        return this.rawResourceDataSource;
    }

    private ib3 getRtmpDataSource() {
        ib3 ib3Var = this.rtmpDataSource;
        if (ib3Var == null) {
            try {
                ib3 ib3Var2 = (ib3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = ib3Var2;
                addListenersToDataSource(ib3Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                nhc.k("Error instantiating RTMP extension", e);
                return null;
            }
            ib3 ib3Var3 = this.rtmpDataSource;
            if (ib3Var3 == null) {
                ib3 ib3Var4 = this.baseDataSource;
                this.rtmpDataSource = ib3Var4;
                return ib3Var4;
            }
            return ib3Var3;
        }
        return ib3Var;
    }

    private ib3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            xk4 xk4Var = new xk4();
            this.streamLoadOperation = xk4Var;
            addListenersToDataSource(xk4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(ib3 ib3Var, olc olcVar) {
        if (ib3Var != null) {
            ib3Var.addTransferListener(olcVar);
        }
    }

    @Override
    public void addTransferListener(olc olcVar) {
        this.baseDataSource.addTransferListener(olcVar);
        this.transferListeners.add(olcVar);
        maybeAddListenerToDataSource(this.fileDataSource, olcVar);
        maybeAddListenerToDataSource(this.assetDataSource, olcVar);
        maybeAddListenerToDataSource(this.contentDataSource, olcVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, olcVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, olcVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, olcVar);
    }

    @Override
    public void close() {
        ib3 ib3Var = this.dataSource;
        if (ib3Var != null) {
            try {
                ib3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        ib3 ib3Var = this.dataSource;
        if (ib3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return ib3Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        ib3 ib3Var = this.dataSource;
        if (ib3Var == null) {
            return null;
        }
        return ib3Var.getUri();
    }

    @Override
    public long open(ob3 ob3Var) {
        boolean z;
        ib3 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        Uri uri = ob3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(ob3Var.a.toString().substring(8)));
            nb3 a = ob3Var.a();
            a.a = uri;
            ob3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ovc.a;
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
        return fileDataSource.open(ob3Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        ib3 ib3Var = this.dataSource;
        ib3Var.getClass();
        return ib3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new fg3(str, i, i2, z, new lu4((byte) 5)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, olc olcVar, ib3 ib3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, ib3Var, longSparseArray);
        if (olcVar != null) {
            this.transferListeners.add(olcVar);
            ib3Var.addTransferListener(olcVar);
        }
    }
}
