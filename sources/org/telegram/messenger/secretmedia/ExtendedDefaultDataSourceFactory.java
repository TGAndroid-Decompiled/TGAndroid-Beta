package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;
public final class ExtendedDefaultDataSourceFactory implements gb3 {
    private final gb3 baseDataSourceFactory;
    private final Context context;
    private final olc listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, olc olcVar, gb3 gb3Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = olcVar;
        this.baseDataSourceFactory = gb3Var;
    }

    @Override
    public ExtendedDefaultDataSource createDataSource() {
        return new ExtendedDefaultDataSource(this.context, this.listener, this.baseDataSourceFactory.createDataSource(), this.mtprotoUris);
    }

    public void putDocumentUri(long j, Uri uri) {
        this.mtprotoUris.put(j, uri);
    }

    public ExtendedDefaultDataSourceFactory(android.content.Context r3, java.lang.String r4, defpackage.olc r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory.<init>(android.content.Context, java.lang.String, olc):void");
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (olc) null);
    }
}
