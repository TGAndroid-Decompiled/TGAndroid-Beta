package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class zc3 implements h93 {
    public final Context a;
    public final ArrayList b;
    public final h93 c;
    public of4 d;
    public ty e;
    public px2 f;
    public h93 h;
    public m3f n;
    public a93 r;
    public mb9 s;
    public h93 w;

    public zc3(Context context, h93 h93Var) {
        this.a = context.getApplicationContext();
        h93Var.getClass();
        this.c = h93Var;
        this.b = new ArrayList();
    }

    public static void b(h93 h93Var, yxe yxeVar) {
        if (h93Var != null) {
            h93Var.addTransferListener(yxeVar);
        }
    }

    public final void a(h93 h93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                h93Var.addTransferListener((yxe) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(yxe yxeVar) {
        yxeVar.getClass();
        this.c.addTransferListener(yxeVar);
        this.b.add(yxeVar);
        b(this.d, yxeVar);
        b(this.e, yxeVar);
        b(this.f, yxeVar);
        b(this.h, yxeVar);
        b(this.n, yxeVar);
        b(this.r, yxeVar);
        b(this.s, yxeVar);
    }

    @Override
    public final void close() {
        h93 h93Var = this.w;
        if (h93Var != null) {
            try {
                h93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        h93 h93Var = this.w;
        if (h93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return h93Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        h93 h93Var = this.w;
        if (h93Var == null) {
            return null;
        }
        return h93Var.getUri();
    }

    @Override
    public final long open(n93 n93Var) {
        boolean z;
        h93 h93Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        Uri uri = n93Var.a;
        String scheme = uri.getScheme();
        String str = t7f.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    ty tyVar = new ty(context);
                    this.e = tyVar;
                    a(tyVar);
                }
                h93Var = this.e;
                this.w = h93Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    px2 px2Var = new px2(context);
                    this.f = px2Var;
                    a(px2Var);
                }
                h93Var = this.f;
                this.w = h93Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                h93 h93Var2 = this.c;
                if (equals) {
                    h93Var = this.h;
                    if (h93Var == null) {
                        try {
                            h93 h93Var3 = (h93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = h93Var3;
                            a(h93Var3);
                        } catch (ClassNotFoundException unused) {
                            cdg.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            wte.i("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        h93 h93Var4 = this.h;
                        if (h93Var4 == null) {
                            this.h = h93Var2;
                        } else {
                            h93Var2 = h93Var4;
                        }
                        h93Var = h93Var2;
                    }
                    this.w = h93Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        m3f m3fVar = new m3f();
                        this.n = m3fVar;
                        a(m3fVar);
                    }
                    h93Var = this.n;
                    this.w = h93Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? qh0Var = new qh0(false);
                        this.r = qh0Var;
                        a(qh0Var);
                    }
                    h93Var = this.r;
                    this.w = h93Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = h93Var2;
                    h93Var = h93Var2;
                } else {
                    if (this.s == null) {
                        mb9 mb9Var = new mb9(context);
                        this.s = mb9Var;
                        a(mb9Var);
                    }
                    h93Var = this.s;
                    this.w = h93Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    ty tyVar2 = new ty(context);
                    this.e = tyVar2;
                    a(tyVar2);
                }
                h93Var = this.e;
                this.w = h93Var;
            } else {
                if (this.d == null) {
                    ?? qh0Var2 = new qh0(false);
                    this.d = qh0Var2;
                    a(qh0Var2);
                }
                h93Var = this.d;
                this.w = h93Var;
            }
        }
        return h93Var.open(n93Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        h93 h93Var = this.w;
        h93Var.getClass();
        return h93Var.read(bArr, i, i2);
    }
}
