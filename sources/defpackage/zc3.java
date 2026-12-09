package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class zc3 implements q93 {
    public final Context a;
    public final ArrayList b;
    public final q93 c;
    public ge4 d;
    public iy e;
    public ay2 f;
    public q93 h;
    public bhc n;
    public j93 r;
    public eb9 s;
    public q93 w;

    public zc3(Context context, q93 q93Var) {
        this.a = context.getApplicationContext();
        q93Var.getClass();
        this.c = q93Var;
        this.b = new ArrayList();
    }

    public static void e(q93 q93Var, hbc hbcVar) {
        if (q93Var != null) {
            q93Var.addTransferListener(hbcVar);
        }
    }

    public final void a(q93 q93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                q93Var.addTransferListener((hbc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.c.addTransferListener(hbcVar);
        this.b.add(hbcVar);
        e(this.d, hbcVar);
        e(this.e, hbcVar);
        e(this.f, hbcVar);
        e(this.h, hbcVar);
        e(this.n, hbcVar);
        e(this.r, hbcVar);
        e(this.s, hbcVar);
    }

    @Override
    public final void close() {
        q93 q93Var = this.w;
        if (q93Var != null) {
            try {
                q93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        q93 q93Var = this.w;
        if (q93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return q93Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        q93 q93Var = this.w;
        if (q93Var == null) {
            return null;
        }
        return q93Var.getUri();
    }

    @Override
    public final long open(w93 w93Var) {
        boolean z;
        q93 q93Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        Uri uri = w93Var.a;
        String scheme = uri.getScheme();
        String str = wkc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    iy iyVar = new iy(context);
                    this.e = iyVar;
                    a(iyVar);
                }
                q93Var = this.e;
                this.w = q93Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    ay2 ay2Var = new ay2(context);
                    this.f = ay2Var;
                    a(ay2Var);
                }
                q93Var = this.f;
                this.w = q93Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                q93 q93Var2 = this.c;
                if (equals) {
                    q93Var = this.h;
                    if (q93Var == null) {
                        try {
                            q93 q93Var3 = (q93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = q93Var3;
                            a(q93Var3);
                        } catch (ClassNotFoundException unused) {
                            ood.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            ffc.g("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        q93 q93Var4 = this.h;
                        if (q93Var4 == null) {
                            this.h = q93Var2;
                        } else {
                            q93Var2 = q93Var4;
                        }
                        q93Var = q93Var2;
                    }
                    this.w = q93Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        bhc bhcVar = new bhc();
                        this.n = bhcVar;
                        a(bhcVar);
                    }
                    q93Var = this.n;
                    this.w = q93Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? ah0Var = new ah0(false);
                        this.r = ah0Var;
                        a(ah0Var);
                    }
                    q93Var = this.r;
                    this.w = q93Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = q93Var2;
                    q93Var = q93Var2;
                } else {
                    if (this.s == null) {
                        eb9 eb9Var = new eb9(context);
                        this.s = eb9Var;
                        a(eb9Var);
                    }
                    q93Var = this.s;
                    this.w = q93Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    iy iyVar2 = new iy(context);
                    this.e = iyVar2;
                    a(iyVar2);
                }
                q93Var = this.e;
                this.w = q93Var;
            } else {
                if (this.d == null) {
                    ?? ah0Var2 = new ah0(false);
                    this.d = ah0Var2;
                    a(ah0Var2);
                }
                q93Var = this.d;
                this.w = q93Var;
            }
        }
        return q93Var.open(w93Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        q93 q93Var = this.w;
        q93Var.getClass();
        return q93Var.read(bArr, i, i2);
    }
}
