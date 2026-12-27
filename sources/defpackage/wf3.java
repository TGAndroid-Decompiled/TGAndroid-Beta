package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class wf3 implements ec3 {
    public final Context a;
    public final ArrayList b;
    public final ec3 c;
    public gj4 d;
    public iz e;
    public j03 f;
    public ec3 h;
    public uce n;
    public xb3 r;
    public nk9 s;
    public ec3 w;

    public wf3(Context context, ec3 ec3Var) {
        this.a = context.getApplicationContext();
        ec3Var.getClass();
        this.c = ec3Var;
        this.b = new ArrayList();
    }

    public static void c(ec3 ec3Var, w6e w6eVar) {
        if (ec3Var != null) {
            ec3Var.addTransferListener(w6eVar);
        }
    }

    public final void a(ec3 ec3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ec3Var.addTransferListener((w6e) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        this.c.addTransferListener(w6eVar);
        this.b.add(w6eVar);
        c(this.d, w6eVar);
        c(this.e, w6eVar);
        c(this.f, w6eVar);
        c(this.h, w6eVar);
        c(this.n, w6eVar);
        c(this.r, w6eVar);
        c(this.s, w6eVar);
    }

    @Override
    public final void close() {
        ec3 ec3Var = this.w;
        if (ec3Var != null) {
            try {
                ec3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        ec3 ec3Var = this.w;
        if (ec3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return ec3Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        ec3 ec3Var = this.w;
        if (ec3Var == null) {
            return null;
        }
        return ec3Var.getUri();
    }

    @Override
    public final long open(kc3 kc3Var) {
        boolean z;
        ec3 ec3Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        Uri uri = kc3Var.a;
        String scheme = uri.getScheme();
        String str = ghe.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    iz izVar = new iz(context);
                    this.e = izVar;
                    a(izVar);
                }
                ec3Var = this.e;
                this.w = ec3Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    j03 j03Var = new j03(context);
                    this.f = j03Var;
                    a(j03Var);
                }
                ec3Var = this.f;
                this.w = ec3Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                ec3 ec3Var2 = this.c;
                if (equals) {
                    ec3Var = this.h;
                    if (ec3Var == null) {
                        try {
                            ec3 ec3Var3 = (ec3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = ec3Var3;
                            a(ec3Var3);
                        } catch (ClassNotFoundException unused) {
                            rmf.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            zwd.h("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        ec3 ec3Var4 = this.h;
                        if (ec3Var4 == null) {
                            this.h = ec3Var2;
                        } else {
                            ec3Var2 = ec3Var4;
                        }
                        ec3Var = ec3Var2;
                    }
                    this.w = ec3Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        uce uceVar = new uce();
                        this.n = uceVar;
                        a(uceVar);
                    }
                    ec3Var = this.n;
                    this.w = ec3Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? ji0Var = new ji0(false);
                        this.r = ji0Var;
                        a(ji0Var);
                    }
                    ec3Var = this.r;
                    this.w = ec3Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = ec3Var2;
                    ec3Var = ec3Var2;
                } else {
                    if (this.s == null) {
                        nk9 nk9Var = new nk9(context);
                        this.s = nk9Var;
                        a(nk9Var);
                    }
                    ec3Var = this.s;
                    this.w = ec3Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    iz izVar2 = new iz(context);
                    this.e = izVar2;
                    a(izVar2);
                }
                ec3Var = this.e;
                this.w = ec3Var;
            } else {
                if (this.d == null) {
                    ?? ji0Var2 = new ji0(false);
                    this.d = ji0Var2;
                    a(ji0Var2);
                }
                ec3Var = this.d;
                this.w = ec3Var;
            }
        }
        return ec3Var.open(kc3Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        ec3 ec3Var = this.w;
        ec3Var.getClass();
        return ec3Var.read(bArr, i, i2);
    }
}
