package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xlb implements xe8 {
    public final rfb a;
    public final ArrayList b;
    public final Context c;
    public final gmb d;

    public xlb(gmb gmbVar, rfb rfbVar, ArrayList arrayList, Context context) {
        this.d = gmbVar;
        this.a = rfbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        gmb gmbVar = this.d;
        if (gmbVar.K == i && gmbVar.J == j) {
            return;
        }
        gmbVar.J = j;
        gmbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        gmb gmbVar = this.d;
        e eVar = gmbVar.f;
        if (gmbVar.b) {
            if (!gmbVar.c) {
                if (z) {
                    bm.X2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = gmbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            gmbVar.n.updateViewLayout(gmbVar.s, layoutParams);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        String uri2;
        String uri3;
        long j2;
        fmb fmbVar;
        gmb gmbVar = this.d;
        ArrayList arrayList = gmbVar.M0;
        if (!gmbVar.H0 && gmbVar.V >= 0.9f) {
            Uri uri4 = gmbVar.F0;
            if (uri4 == null) {
                uri2 = null;
            } else {
                uri2 = uri4.toString();
            }
            if (uri == null) {
                uri3 = null;
            } else {
                uri3 = uri.toString();
            }
            boolean equals = TextUtils.equals(uri2, uri3);
            boolean z = true;
            if (equals && (fmbVar = gmbVar.A0) != null) {
                if (equals) {
                    gmbVar.G0 = k40Var;
                    k40Var.c = fmbVar;
                    k40Var.b = null;
                    fmbVar.setSpeed(gmb.B1);
                    k40 k40Var2 = gmbVar.G0;
                    k40Var2.a = gmbVar.A0.firstFrameRendered;
                    k40Var2.e = gmbVar.z0;
                    k40Var2.f = gmbVar.C0;
                    k40Var2.d = gmbVar.D0;
                    zf4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                gmbVar.F0 = uri;
                og6 og6Var = gmbVar.E0;
                if (og6Var != null) {
                    og6Var.e(0L, null);
                }
                ng6 ng6Var = gmbVar.B0;
                if (ng6Var != null) {
                    if (ng6Var.n) {
                        ng6Var.d();
                    } else {
                        ng6Var.h();
                    }
                    gmbVar.B0 = null;
                }
                fmb fmbVar2 = gmbVar.A0;
                if (fmbVar2 != null) {
                    fmbVar2.release(null);
                    gmbVar.A0 = null;
                }
                k40 k40Var3 = gmbVar.G0;
                if (k40Var3 != null) {
                    k40Var3.c = null;
                    k40Var3.b = null;
                    k40Var3.a = false;
                    k40Var3.e = null;
                    k40Var3.f = null;
                    k40Var3.d = null;
                    k40Var3.m();
                    gmbVar.G0 = null;
                }
                if (uri != null) {
                    gmbVar.G0 = k40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((fmb) arrayList.get(i)).uri.equals(uri)) {
                            gmbVar.A0 = (fmb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    fmb fmbVar3 = gmbVar.A0;
                    if (fmbVar3 == null) {
                        fmbVar3 = new fmb(gmbVar, gmbVar.D0, gmbVar.C0);
                        gmbVar.A0 = fmbVar3;
                        fmbVar3.document = document;
                    }
                    fmbVar3.uri = uri;
                    fmbVar3.setSpeed(gmb.B1);
                    k40 k40Var4 = gmbVar.G0;
                    fmb fmbVar4 = gmbVar.A0;
                    k40Var4.c = fmbVar4;
                    k40Var4.a = false;
                    k40Var4.e = gmbVar.z0;
                    k40Var4.f = gmbVar.C0;
                    k40Var4.d = gmbVar.D0;
                    k40Var4.b = null;
                    TLRPC.Document document2 = fmbVar4.document;
                    if (document2 != null) {
                        fh4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = fh4.I;
                    }
                    uf4.H(gmbVar.h).i(3, gmbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = gmbVar.t1;
                        if (j3 != 0) {
                            gmbVar.G0.a = true;
                            j2 = j3;
                            zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((fmb) gmbVar.G0.c).start(false, gmbVar.A(), uri, j2, gmb.D1, gmb.B1);
                            gmbVar.G0.m();
                        }
                    }
                    j2 = j;
                    zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((fmb) gmbVar.G0.c).start(false, gmbVar.A(), uri, j2, gmb.D1, gmb.B1);
                    gmbVar.G0.m();
                } else {
                    zf4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            gmbVar.t1 = 0L;
            gmbVar.U();
            return;
        }
        og6 og6Var2 = gmbVar.E0;
        if (og6Var2 != null) {
            og6Var2.e(0L, null);
        }
        ng6 ng6Var2 = gmbVar.B0;
        if (ng6Var2 != null) {
            if (ng6Var2.n) {
                ng6Var2.d();
            } else {
                ng6Var2.h();
            }
            gmbVar.B0 = null;
        }
        zf4.b("StoryViewer requestPlayer ignored, because closed: " + gmbVar.H0 + ", " + gmbVar.V);
        k40Var.a = false;
        k40Var.c = null;
        k40Var.b = null;
    }

    public final void d(float f) {
        gmb gmbVar = this.d;
        if (gmbVar.s0 != f) {
            gmbVar.s0 = f;
            gmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        fmb fmbVar;
        gmb gmbVar = this.d;
        if (!gmbVar.f1 && z && gmbVar.l0) {
            gmbVar.l0 = false;
            k40 k40Var = gmbVar.G0;
            if (k40Var != null && (fmbVar = (fmb) k40Var.c) != null) {
                fmbVar.setSeeking(false);
            }
            bf8 w = gmbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        gmbVar.f1 = z;
        gmbVar.U();
    }

    public final void g(boolean z) {
        gmb gmbVar = this.d;
        gmbVar.X0 = z;
        gmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        gmb gmbVar = this.d;
        og6 og6Var = gmbVar.E0;
        int i3 = 8;
        if (og6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            og6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = gmbVar.D0;
        if (surfaceView != null) {
            if (z) {
                i = 8;
            } else if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            surfaceView.setVisibility(i);
        }
        ylb ylbVar = gmbVar.C0;
        if (ylbVar != null) {
            if (!z) {
                i3 = 0;
            }
            ylbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        gmb gmbVar = this.d;
        rfb rfbVar = this.a;
        if (rfbVar != null) {
            if (gmbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(gmbVar.o0.y0);
            if (gmbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(gmbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!gmbVar.o0.E(true)) {
                    gmbVar.o(false);
                    return;
                }
                gmbVar.o0.H0 = new gza(this, rfbVar, arrayList, (byte) 28);
                return;
            }
            gmbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(gmbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!gmbVar.o0.E(true)) {
                gmbVar.o(false);
                return;
            }
            gmbVar.o0.H0 = new i09(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        gmbVar.o(false);
    }
}
