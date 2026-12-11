package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class xc3 implements o93 {
    public final Context a;
    public final ArrayList b;
    public final o93 c;
    public fe4 d;
    public hy e;
    public xx2 f;
    public o93 h;
    public pgc n;
    public h93 r;
    public va9 s;
    public o93 w;

    public xc3(Context context, o93 o93Var) {
        this.a = context.getApplicationContext();
        o93Var.getClass();
        this.c = o93Var;
        this.b = new ArrayList();
    }

    public static void e(o93 o93Var, bbc bbcVar) {
        if (o93Var != null) {
            o93Var.addTransferListener(bbcVar);
        }
    }

    public final void a(o93 o93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                o93Var.addTransferListener((bbc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        this.c.addTransferListener(bbcVar);
        this.b.add(bbcVar);
        e(this.d, bbcVar);
        e(this.e, bbcVar);
        e(this.f, bbcVar);
        e(this.h, bbcVar);
        e(this.n, bbcVar);
        e(this.r, bbcVar);
        e(this.s, bbcVar);
    }

    @Override
    public final void close() {
        o93 o93Var = this.w;
        if (o93Var != null) {
            try {
                o93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        o93 o93Var = this.w;
        if (o93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return o93Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        o93 o93Var = this.w;
        if (o93Var == null) {
            return null;
        }
        return o93Var.getUri();
    }

    @Override
    public final long open(u93 u93Var) {
        boolean z;
        o93 o93Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        Uri uri = u93Var.a;
        String scheme = uri.getScheme();
        String str = nkc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    hy hyVar = new hy(context);
                    this.e = hyVar;
                    a(hyVar);
                }
                o93Var = this.e;
                this.w = o93Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    xx2 xx2Var = new xx2(context);
                    this.f = xx2Var;
                    a(xx2Var);
                }
                o93Var = this.f;
                this.w = o93Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                o93 o93Var2 = this.c;
                if (equals) {
                    o93Var = this.h;
                    if (o93Var == null) {
                        try {
                            o93 o93Var3 = (o93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = o93Var3;
                            a(o93Var3);
                        } catch (ClassNotFoundException unused) {
                            hod.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            odc.g("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        o93 o93Var4 = this.h;
                        if (o93Var4 == null) {
                            this.h = o93Var2;
                        } else {
                            o93Var2 = o93Var4;
                        }
                        o93Var = o93Var2;
                    }
                    this.w = o93Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        pgc pgcVar = new pgc();
                        this.n = pgcVar;
                        a(pgcVar);
                    }
                    o93Var = this.n;
                    this.w = o93Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? ah0Var = new ah0(false);
                        this.r = ah0Var;
                        a(ah0Var);
                    }
                    o93Var = this.r;
                    this.w = o93Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = o93Var2;
                    o93Var = o93Var2;
                } else {
                    if (this.s == null) {
                        va9 va9Var = new va9(context);
                        this.s = va9Var;
                        a(va9Var);
                    }
                    o93Var = this.s;
                    this.w = o93Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    hy hyVar2 = new hy(context);
                    this.e = hyVar2;
                    a(hyVar2);
                }
                o93Var = this.e;
                this.w = o93Var;
            } else {
                if (this.d == null) {
                    ?? ah0Var2 = new ah0(false);
                    this.d = ah0Var2;
                    a(ah0Var2);
                }
                o93Var = this.d;
                this.w = o93Var;
            }
        }
        return o93Var.open(u93Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        o93 o93Var = this.w;
        o93Var.getClass();
        return o93Var.read(bArr, i, i2);
    }
}
