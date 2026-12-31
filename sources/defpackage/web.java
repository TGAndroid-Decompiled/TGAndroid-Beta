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
public final class web implements tb8 {
    public final l8b a;
    public final ArrayList b;
    public final Context c;
    public final efb d;

    public web(efb efbVar, l8b l8bVar, ArrayList arrayList, Context context) {
        this.d = efbVar;
        this.a = l8bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        efb efbVar = this.d;
        if (efbVar.N == i && efbVar.M == j) {
            return;
        }
        efbVar.M = j;
        efbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        efb efbVar = this.d;
        e eVar = efbVar.f;
        if (efbVar.b) {
            if (!efbVar.c) {
                if (z) {
                    pm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = efbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            efbVar.n.updateViewLayout(efbVar.s, layoutParams);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, y40 y40Var) {
        String uri2;
        String uri3;
        long j2;
        dfb dfbVar;
        efb efbVar = this.d;
        ArrayList arrayList = efbVar.P0;
        if (!efbVar.K0 && efbVar.Y >= 0.9f) {
            Uri uri4 = efbVar.I0;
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
            if (equals && (dfbVar = efbVar.D0) != null) {
                if (equals) {
                    efbVar.J0 = y40Var;
                    y40Var.c = dfbVar;
                    y40Var.b = null;
                    dfbVar.setSpeed(efb.E1);
                    y40 y40Var2 = efbVar.J0;
                    y40Var2.a = efbVar.D0.firstFrameRendered;
                    y40Var2.e = efbVar.C0;
                    y40Var2.f = efbVar.F0;
                    y40Var2.d = efbVar.G0;
                    qe4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                efbVar.I0 = uri;
                jd6 jd6Var = efbVar.H0;
                if (jd6Var != null) {
                    jd6Var.e(0L, null);
                }
                id6 id6Var = efbVar.E0;
                if (id6Var != null) {
                    if (id6Var.n) {
                        id6Var.d();
                    } else {
                        id6Var.h();
                    }
                    efbVar.E0 = null;
                }
                dfb dfbVar2 = efbVar.D0;
                if (dfbVar2 != null) {
                    dfbVar2.release(null);
                    efbVar.D0 = null;
                }
                y40 y40Var3 = efbVar.J0;
                if (y40Var3 != null) {
                    y40Var3.c = null;
                    y40Var3.b = null;
                    y40Var3.a = false;
                    y40Var3.e = null;
                    y40Var3.f = null;
                    y40Var3.d = null;
                    y40Var3.m();
                    efbVar.J0 = null;
                }
                if (uri != null) {
                    efbVar.J0 = y40Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((dfb) arrayList.get(i)).uri.equals(uri)) {
                            efbVar.D0 = (dfb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    dfb dfbVar3 = efbVar.D0;
                    if (dfbVar3 == null) {
                        dfbVar3 = new dfb(efbVar, efbVar.G0, efbVar.F0);
                        efbVar.D0 = dfbVar3;
                        dfbVar3.document = document;
                    }
                    dfbVar3.uri = uri;
                    dfbVar3.setSpeed(efb.E1);
                    y40 y40Var4 = efbVar.J0;
                    dfb dfbVar4 = efbVar.D0;
                    y40Var4.c = dfbVar4;
                    y40Var4.a = false;
                    y40Var4.e = efbVar.C0;
                    y40Var4.f = efbVar.F0;
                    y40Var4.d = efbVar.G0;
                    y40Var4.b = null;
                    TLRPC.Document document2 = dfbVar4.document;
                    if (document2 != null) {
                        yf4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = yf4.L;
                    }
                    le4.I(efbVar.h).i(3, efbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = efbVar.w1;
                        if (j3 != 0) {
                            efbVar.J0.a = true;
                            j2 = j3;
                            qe4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((dfb) efbVar.J0.c).start(false, efbVar.A(), uri, j2, efb.G1, efb.E1);
                            efbVar.J0.m();
                        }
                    }
                    j2 = j;
                    qe4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((dfb) efbVar.J0.c).start(false, efbVar.A(), uri, j2, efb.G1, efb.E1);
                    efbVar.J0.m();
                } else {
                    qe4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            efbVar.w1 = 0L;
            efbVar.U();
            return;
        }
        jd6 jd6Var2 = efbVar.H0;
        if (jd6Var2 != null) {
            jd6Var2.e(0L, null);
        }
        id6 id6Var2 = efbVar.E0;
        if (id6Var2 != null) {
            if (id6Var2.n) {
                id6Var2.d();
            } else {
                id6Var2.h();
            }
            efbVar.E0 = null;
        }
        qe4.b("StoryViewer requestPlayer ignored, because closed: " + efbVar.K0 + ", " + efbVar.Y);
        y40Var.a = false;
        y40Var.c = null;
        y40Var.b = null;
    }

    public final void d(float f) {
        efb efbVar = this.d;
        if (efbVar.v0 != f) {
            efbVar.v0 = f;
            efbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        dfb dfbVar;
        efb efbVar = this.d;
        if (!efbVar.i1 && z && efbVar.o0) {
            efbVar.o0 = false;
            y40 y40Var = efbVar.J0;
            if (y40Var != null && (dfbVar = (dfb) y40Var.c) != null) {
                dfbVar.setSeeking(false);
            }
            xb8 x = efbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        efbVar.i1 = z;
        efbVar.U();
    }

    public final void g(boolean z) {
        efb efbVar = this.d;
        efbVar.a1 = z;
        efbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        efb efbVar = this.d;
        jd6 jd6Var = efbVar.H0;
        int i3 = 8;
        if (jd6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jd6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = efbVar.G0;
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
        iu5 iu5Var = efbVar.F0;
        if (iu5Var != null) {
            if (!z) {
                i3 = 0;
            }
            iu5Var.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        efb efbVar = this.d;
        l8b l8bVar = this.a;
        if (l8bVar != null) {
            if (efbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(efbVar.r0.B0);
            if (efbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(efbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!efbVar.r0.E(true)) {
                    efbVar.o(false);
                    return;
                }
                efbVar.r0.K0 = new w7b(this, l8bVar, arrayList, (byte) 9);
                return;
            }
            efbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(efbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!efbVar.r0.E(true)) {
                efbVar.o(false);
                return;
            }
            efbVar.r0.K0 = new lw8(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        efbVar.o(false);
    }
}
