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
public final class yhb implements jb8 {
    public final qbb a;
    public final ArrayList b;
    public final Context c;
    public final hib d;

    public yhb(hib hibVar, qbb qbbVar, ArrayList arrayList, Context context) {
        this.d = hibVar;
        this.a = qbbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        hib hibVar = this.d;
        if (hibVar.K == i && hibVar.J == j) {
            return;
        }
        hibVar.J = j;
        hibVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        hib hibVar = this.d;
        e eVar = hibVar.f;
        if (hibVar.b) {
            if (!hibVar.c) {
                if (z) {
                    ol.V2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = hibVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            hibVar.n.updateViewLayout(hibVar.s, layoutParams);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, z30 z30Var) {
        String uri2;
        String uri3;
        long j2;
        gib gibVar;
        hib hibVar = this.d;
        ArrayList arrayList = hibVar.M0;
        if (!hibVar.H0 && hibVar.V >= 0.9f) {
            Uri uri4 = hibVar.F0;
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
            if (equals && (gibVar = hibVar.A0) != null) {
                if (equals) {
                    hibVar.G0 = z30Var;
                    z30Var.c = gibVar;
                    z30Var.b = null;
                    gibVar.setSpeed(hib.B1);
                    z30 z30Var2 = hibVar.G0;
                    z30Var2.a = hibVar.A0.firstFrameRendered;
                    z30Var2.e = hibVar.z0;
                    z30Var2.f = hibVar.C0;
                    z30Var2.d = hibVar.D0;
                    ve4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                hibVar.F0 = uri;
                yd6 yd6Var = hibVar.E0;
                if (yd6Var != null) {
                    yd6Var.e(0L, null);
                }
                xd6 xd6Var = hibVar.B0;
                if (xd6Var != null) {
                    if (xd6Var.n) {
                        xd6Var.d();
                    } else {
                        xd6Var.h();
                    }
                    hibVar.B0 = null;
                }
                gib gibVar2 = hibVar.A0;
                if (gibVar2 != null) {
                    gibVar2.release(null);
                    hibVar.A0 = null;
                }
                z30 z30Var3 = hibVar.G0;
                if (z30Var3 != null) {
                    z30Var3.c = null;
                    z30Var3.b = null;
                    z30Var3.a = false;
                    z30Var3.e = null;
                    z30Var3.f = null;
                    z30Var3.d = null;
                    z30Var3.m();
                    hibVar.G0 = null;
                }
                if (uri != null) {
                    hibVar.G0 = z30Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((gib) arrayList.get(i)).uri.equals(uri)) {
                            hibVar.A0 = (gib) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    gib gibVar3 = hibVar.A0;
                    if (gibVar3 == null) {
                        gibVar3 = new gib(hibVar, hibVar.D0, hibVar.C0);
                        hibVar.A0 = gibVar3;
                        gibVar3.document = document;
                    }
                    gibVar3.uri = uri;
                    gibVar3.setSpeed(hib.B1);
                    z30 z30Var4 = hibVar.G0;
                    gib gibVar4 = hibVar.A0;
                    z30Var4.c = gibVar4;
                    z30Var4.a = false;
                    z30Var4.e = hibVar.z0;
                    z30Var4.f = hibVar.C0;
                    z30Var4.d = hibVar.D0;
                    z30Var4.b = null;
                    TLRPC.Document document2 = gibVar4.document;
                    if (document2 != null) {
                        ag4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ag4.I;
                    }
                    qe4.H(hibVar.h).i(3, hibVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = hibVar.t1;
                        if (j3 != 0) {
                            hibVar.G0.a = true;
                            j2 = j3;
                            ve4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((gib) hibVar.G0.c).start(false, hibVar.A(), uri, j2, hib.D1, hib.B1);
                            hibVar.G0.m();
                        }
                    }
                    j2 = j;
                    ve4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((gib) hibVar.G0.c).start(false, hibVar.A(), uri, j2, hib.D1, hib.B1);
                    hibVar.G0.m();
                } else {
                    ve4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            hibVar.t1 = 0L;
            hibVar.U();
            return;
        }
        yd6 yd6Var2 = hibVar.E0;
        if (yd6Var2 != null) {
            yd6Var2.e(0L, null);
        }
        xd6 xd6Var2 = hibVar.B0;
        if (xd6Var2 != null) {
            if (xd6Var2.n) {
                xd6Var2.d();
            } else {
                xd6Var2.h();
            }
            hibVar.B0 = null;
        }
        ve4.b("StoryViewer requestPlayer ignored, because closed: " + hibVar.H0 + ", " + hibVar.V);
        z30Var.a = false;
        z30Var.c = null;
        z30Var.b = null;
    }

    public final void d(float f) {
        hib hibVar = this.d;
        if (hibVar.s0 != f) {
            hibVar.s0 = f;
            hibVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        gib gibVar;
        hib hibVar = this.d;
        if (!hibVar.f1 && z && hibVar.l0) {
            hibVar.l0 = false;
            z30 z30Var = hibVar.G0;
            if (z30Var != null && (gibVar = (gib) z30Var.c) != null) {
                gibVar.setSeeking(false);
            }
            ob8 x = hibVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        hibVar.f1 = z;
        hibVar.U();
    }

    public final void g(boolean z) {
        hib hibVar = this.d;
        hibVar.X0 = z;
        hibVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        hib hibVar = this.d;
        yd6 yd6Var = hibVar.E0;
        int i3 = 8;
        if (yd6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            yd6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = hibVar.D0;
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
        zhb zhbVar = hibVar.C0;
        if (zhbVar != null) {
            if (!z) {
                i3 = 0;
            }
            zhbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        hib hibVar = this.d;
        qbb qbbVar = this.a;
        if (qbbVar != null) {
            if (hibVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(hibVar.o0.y0);
            if (hibVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(hibVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!hibVar.o0.E(true)) {
                    hibVar.o(false);
                    return;
                }
                hibVar.o0.H0 = new jya(this, qbbVar, arrayList, (byte) 23);
                return;
            }
            hibVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(hibVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!hibVar.o0.E(true)) {
                hibVar.o(false);
                return;
            }
            hibVar.o0.H0 = new q49(this, arrayList2, indexOf2, (byte) 22);
            return;
        }
        hibVar.o(false);
    }
}
