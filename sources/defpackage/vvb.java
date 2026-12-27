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
public final class vvb implements bn8 {
    public final fpb a;
    public final ArrayList b;
    public final Context c;
    public final ewb d;

    public vvb(ewb ewbVar, fpb fpbVar, ArrayList arrayList, Context context) {
        this.d = ewbVar;
        this.a = fpbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ewb ewbVar = this.d;
        if (ewbVar.N == i && ewbVar.M == j) {
            return;
        }
        ewbVar.M = j;
        ewbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        ewb ewbVar = this.d;
        e eVar = ewbVar.f;
        if (ewbVar.b) {
            if (!ewbVar.c) {
                if (z) {
                    an.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    an.a3(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = ewbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            ewbVar.n.updateViewLayout(ewbVar.s, layoutParams);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, s50 s50Var) {
        String uri2;
        String uri3;
        long j2;
        dwb dwbVar;
        ewb ewbVar = this.d;
        ArrayList arrayList = ewbVar.P0;
        if (!ewbVar.K0 && ewbVar.Y >= 0.9f) {
            Uri uri4 = ewbVar.I0;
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
            if (equals && (dwbVar = ewbVar.D0) != null) {
                if (equals) {
                    ewbVar.J0 = s50Var;
                    s50Var.c = dwbVar;
                    s50Var.b = null;
                    dwbVar.setSpeed(ewb.E1);
                    s50 s50Var2 = ewbVar.J0;
                    s50Var2.a = ewbVar.D0.firstFrameRendered;
                    s50Var2.e = ewbVar.C0;
                    s50Var2.f = ewbVar.F0;
                    s50Var2.d = ewbVar.G0;
                    mk4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                ewbVar.I0 = uri;
                zm6 zm6Var = ewbVar.H0;
                if (zm6Var != null) {
                    zm6Var.e(0L, null);
                }
                ym6 ym6Var = ewbVar.E0;
                if (ym6Var != null) {
                    if (ym6Var.n) {
                        ym6Var.d();
                    } else {
                        ym6Var.h();
                    }
                    ewbVar.E0 = null;
                }
                dwb dwbVar2 = ewbVar.D0;
                if (dwbVar2 != null) {
                    dwbVar2.release(null);
                    ewbVar.D0 = null;
                }
                s50 s50Var3 = ewbVar.J0;
                if (s50Var3 != null) {
                    s50Var3.c = null;
                    s50Var3.b = null;
                    s50Var3.a = false;
                    s50Var3.e = null;
                    s50Var3.f = null;
                    s50Var3.d = null;
                    s50Var3.m();
                    ewbVar.J0 = null;
                }
                if (uri != null) {
                    ewbVar.J0 = s50Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((dwb) arrayList.get(i)).uri.equals(uri)) {
                            ewbVar.D0 = (dwb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    dwb dwbVar3 = ewbVar.D0;
                    if (dwbVar3 == null) {
                        dwbVar3 = new dwb(ewbVar, ewbVar.G0, ewbVar.F0);
                        ewbVar.D0 = dwbVar3;
                        dwbVar3.document = document;
                    }
                    dwbVar3.uri = uri;
                    dwbVar3.setSpeed(ewb.E1);
                    s50 s50Var4 = ewbVar.J0;
                    dwb dwbVar4 = ewbVar.D0;
                    s50Var4.c = dwbVar4;
                    s50Var4.a = false;
                    s50Var4.e = ewbVar.C0;
                    s50Var4.f = ewbVar.F0;
                    s50Var4.d = ewbVar.G0;
                    s50Var4.b = null;
                    TLRPC.Document document2 = dwbVar4.document;
                    if (document2 != null) {
                        ul4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ul4.L;
                    }
                    hk4.I(ewbVar.h).i(3, ewbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = ewbVar.w1;
                        if (j3 != 0) {
                            ewbVar.J0.a = true;
                            j2 = j3;
                            mk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((dwb) ewbVar.J0.c).start(false, ewbVar.A(), uri, j2, ewb.G1, ewb.E1);
                            ewbVar.J0.m();
                        }
                    }
                    j2 = j;
                    mk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((dwb) ewbVar.J0.c).start(false, ewbVar.A(), uri, j2, ewb.G1, ewb.E1);
                    ewbVar.J0.m();
                } else {
                    mk4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            ewbVar.w1 = 0L;
            ewbVar.U();
            return;
        }
        zm6 zm6Var2 = ewbVar.H0;
        if (zm6Var2 != null) {
            zm6Var2.e(0L, null);
        }
        ym6 ym6Var2 = ewbVar.E0;
        if (ym6Var2 != null) {
            if (ym6Var2.n) {
                ym6Var2.d();
            } else {
                ym6Var2.h();
            }
            ewbVar.E0 = null;
        }
        mk4.b("StoryViewer requestPlayer ignored, because closed: " + ewbVar.K0 + ", " + ewbVar.Y);
        s50Var.a = false;
        s50Var.c = null;
        s50Var.b = null;
    }

    public final void d(float f) {
        ewb ewbVar = this.d;
        if (ewbVar.v0 != f) {
            ewbVar.v0 = f;
            ewbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        dwb dwbVar;
        ewb ewbVar = this.d;
        if (!ewbVar.i1 && z && ewbVar.o0) {
            ewbVar.o0 = false;
            s50 s50Var = ewbVar.J0;
            if (s50Var != null && (dwbVar = (dwb) s50Var.c) != null) {
                dwbVar.setSeeking(false);
            }
            fn8 x = ewbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        ewbVar.i1 = z;
        ewbVar.U();
    }

    public final void g(boolean z) {
        ewb ewbVar = this.d;
        ewbVar.a1 = z;
        ewbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        ewb ewbVar = this.d;
        zm6 zm6Var = ewbVar.H0;
        int i3 = 8;
        if (zm6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            zm6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = ewbVar.G0;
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
        wvb wvbVar = ewbVar.F0;
        if (wvbVar != null) {
            if (!z) {
                i3 = 0;
            }
            wvbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        ewb ewbVar = this.d;
        fpb fpbVar = this.a;
        if (fpbVar != null) {
            if (ewbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(ewbVar.r0.B0);
            if (ewbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(ewbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!ewbVar.r0.E(true)) {
                    ewbVar.o(false);
                    return;
                }
                ewbVar.r0.K0 = new yob(this, fpbVar, arrayList, (byte) 8);
                return;
            }
            ewbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(ewbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!ewbVar.r0.E(true)) {
                ewbVar.o(false);
                return;
            }
            ewbVar.r0.K0 = new p89(this, arrayList2, indexOf2, (byte) 26);
            return;
        }
        ewbVar.o(false);
    }
}
