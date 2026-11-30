package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class za3 implements q73 {
    public final Context a;
    public final ArrayList b;
    public final q73 c;
    public sb4 d;
    public kx e;
    public cw2 f;
    public q73 h;
    public cbc n;
    public j73 r;
    public f59 s;
    public q73 w;

    public za3(Context context, q73 q73Var) {
        this.a = context.getApplicationContext();
        q73Var.getClass();
        this.c = q73Var;
        this.b = new ArrayList();
    }

    public static void f(q73 q73Var, m5c m5cVar) {
        if (q73Var != null) {
            q73Var.addTransferListener(m5cVar);
        }
    }

    public final void a(q73 q73Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                q73Var.addTransferListener((m5c) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        this.c.addTransferListener(m5cVar);
        this.b.add(m5cVar);
        f(this.d, m5cVar);
        f(this.e, m5cVar);
        f(this.f, m5cVar);
        f(this.h, m5cVar);
        f(this.n, m5cVar);
        f(this.r, m5cVar);
        f(this.s, m5cVar);
    }

    @Override
    public final void close() {
        q73 q73Var = this.w;
        if (q73Var != null) {
            try {
                q73Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        q73 q73Var = this.w;
        if (q73Var == null) {
            return Collections.EMPTY_MAP;
        }
        return q73Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        q73 q73Var = this.w;
        if (q73Var == null) {
            return null;
        }
        return q73Var.getUri();
    }

    @Override
    public final long open(w73 w73Var) {
        boolean z;
        q73 q73Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        Uri uri = w73Var.a;
        String scheme = uri.getScheme();
        String str = xec.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    kx kxVar = new kx(context);
                    this.e = kxVar;
                    a(kxVar);
                }
                q73Var = this.e;
                this.w = q73Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    cw2 cw2Var = new cw2(context);
                    this.f = cw2Var;
                    a(cw2Var);
                }
                q73Var = this.f;
                this.w = q73Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                q73 q73Var2 = this.c;
                if (equals) {
                    q73Var = this.h;
                    if (q73Var == null) {
                        try {
                            q73 q73Var3 = (q73) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = q73Var3;
                            a(q73Var3);
                        } catch (ClassNotFoundException unused) {
                            bid.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            wtb.j("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        q73 q73Var4 = this.h;
                        if (q73Var4 == null) {
                            this.h = q73Var2;
                        } else {
                            q73Var2 = q73Var4;
                        }
                        q73Var = q73Var2;
                    }
                    this.w = q73Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        cbc cbcVar = new cbc();
                        this.n = cbcVar;
                        a(cbcVar);
                    }
                    q73Var = this.n;
                    this.w = q73Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? sf0Var = new sf0(false);
                        this.r = sf0Var;
                        a(sf0Var);
                    }
                    q73Var = this.r;
                    this.w = q73Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = q73Var2;
                    q73Var = q73Var2;
                } else {
                    if (this.s == null) {
                        f59 f59Var = new f59(context);
                        this.s = f59Var;
                        a(f59Var);
                    }
                    q73Var = this.s;
                    this.w = q73Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    kx kxVar2 = new kx(context);
                    this.e = kxVar2;
                    a(kxVar2);
                }
                q73Var = this.e;
                this.w = q73Var;
            } else {
                if (this.d == null) {
                    ?? sf0Var2 = new sf0(false);
                    this.d = sf0Var2;
                    a(sf0Var2);
                }
                q73Var = this.d;
                this.w = q73Var;
            }
        }
        return q73Var.open(w73Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        q73 q73Var = this.w;
        q73Var.getClass();
        return q73Var.read(bArr, i, i2);
    }
}
