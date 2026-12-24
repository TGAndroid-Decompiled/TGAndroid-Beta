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
public final class ExtendedDefaultDataSource implements mc3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private mc3 assetDataSource;
    private final mc3 baseDataSource;
    private mc3 contentDataSource;
    private final Context context;
    private mc3 dataSchemeDataSource;
    private mc3 dataSource;
    private mc3 encryptedFileDataSource;
    private mc3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private mc3 rawResourceDataSource;
    private mc3 rtmpDataSource;
    private bm4 streamLoadOperation;
    private final List<snc> transferListeners;

    public ExtendedDefaultDataSource(Context context, mc3 mc3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        mc3Var.getClass();
        this.baseDataSource = mc3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(mc3 mc3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            mc3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private mc3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            kz kzVar = new kz(this.context);
            this.assetDataSource = kzVar;
            addListenersToDataSource(kzVar);
        }
        return this.assetDataSource;
    }

    private mc3 getContentDataSource() {
        if (this.contentDataSource == null) {
            r03 r03Var = new r03(this.context);
            this.contentDataSource = r03Var;
            addListenersToDataSource(r03Var);
        }
        return this.contentDataSource;
    }

    private mc3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            mi0 mi0Var = new mi0(false);
            this.dataSchemeDataSource = mi0Var;
            addListenersToDataSource(mi0Var);
        }
        return this.dataSchemeDataSource;
    }

    private mc3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private mc3 getFileDataSource() {
        if (this.fileDataSource == null) {
            mi0 mi0Var = new mi0(false);
            this.fileDataSource = mi0Var;
            addListenersToDataSource(mi0Var);
        }
        return this.fileDataSource;
    }

    private mc3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            tk9 tk9Var = new tk9(this.context);
            this.rawResourceDataSource = tk9Var;
            addListenersToDataSource(tk9Var);
        }
        return this.rawResourceDataSource;
    }

    private mc3 getRtmpDataSource() {
        mc3 mc3Var = this.rtmpDataSource;
        if (mc3Var == null) {
            try {
                mc3 mc3Var2 = (mc3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.rtmpDataSource = mc3Var2;
                addListenersToDataSource(mc3Var2);
            } catch (ClassNotFoundException unused) {
                Log.w("ExtendedDefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                w5c.i("Error instantiating RTMP extension", e);
                return null;
            }
            mc3 mc3Var3 = this.rtmpDataSource;
            if (mc3Var3 == null) {
                mc3 mc3Var4 = this.baseDataSource;
                this.rtmpDataSource = mc3Var4;
                return mc3Var4;
            }
            return mc3Var3;
        }
        return mc3Var;
    }

    private mc3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            bm4 bm4Var = new bm4();
            this.streamLoadOperation = bm4Var;
            addListenersToDataSource(bm4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(mc3 mc3Var, snc sncVar) {
        if (mc3Var != null) {
            mc3Var.addTransferListener(sncVar);
        }
    }

    @Override
    public void addTransferListener(snc sncVar) {
        this.baseDataSource.addTransferListener(sncVar);
        this.transferListeners.add(sncVar);
        maybeAddListenerToDataSource(this.fileDataSource, sncVar);
        maybeAddListenerToDataSource(this.assetDataSource, sncVar);
        maybeAddListenerToDataSource(this.contentDataSource, sncVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, sncVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, sncVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, sncVar);
    }

    @Override
    public void close() {
        mc3 mc3Var = this.dataSource;
        if (mc3Var != null) {
            try {
                mc3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override
    public Map<String, List<String>> getResponseHeaders() {
        mc3 mc3Var = this.dataSource;
        if (mc3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return mc3Var.getResponseHeaders();
    }

    @Override
    public Uri getUri() {
        mc3 mc3Var = this.dataSource;
        if (mc3Var == null) {
            return null;
        }
        return mc3Var.getUri();
    }

    @Override
    public long open(sc3 sc3Var) {
        boolean z;
        mc3 fileDataSource;
        if (this.dataSource == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        Uri uri = sc3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(sc3Var.a.toString().substring(8)));
            rc3 a = sc3Var.a();
            a.a = uri;
            sc3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ayc.a;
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
        return fileDataSource.open(sc3Var);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        mc3 mc3Var = this.dataSource;
        mc3Var.getClass();
        return mc3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new jh3(str, i, i2, z, new ct4((byte) 5)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, snc sncVar, mc3 mc3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, mc3Var, longSparseArray);
        if (sncVar != null) {
            this.transferListeners.add(sncVar);
            mc3Var.addTransferListener(sncVar);
        }
    }
}
