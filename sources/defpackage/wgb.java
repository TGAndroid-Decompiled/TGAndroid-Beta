package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class wgb extends la {
    public final Context d;
    public final hvb e;
    public final ugb f;
    public td9 h;
    public final ahb n;

    public wgb(ahb ahbVar, Context context, hvb hvbVar, ugb ugbVar, kc8 kc8Var) {
        this.n = ahbVar;
        this.d = context;
        this.e = hvbVar;
        this.f = ugbVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if ((i != 3 || !this.n.a0.v1) && i != 7 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return ((qgb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        qgb qgbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ahb ahbVar = this.n;
        fhb fhbVar = ahbVar.a0;
        ArrayList arrayList = ahbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            qgb qgbVar2 = (qgb) arrayList.get(i);
            int i5 = ue9Var.f;
            View view = ue9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                qgbVar = (qgb) arrayList.get(i6);
            } else {
                qgbVar = null;
            }
            if (qgbVar != null && ((i4 = qgbVar.a) == i5 || (i4 == 9 && qgbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                ehb ehbVar = (ehb) view;
                boolean z3 = qgbVar2.n;
                ehbVar.d(z3, !z3);
                byte b = qgbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    ehbVar.e(b, qgbVar2.j, qgbVar2.g);
                    ehbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = qgbVar2.g;
                    if (user != null) {
                        ehbVar.setUser(user);
                        if (qgbVar2.l && !qgbVar2.k) {
                            f = 0.5f;
                        }
                        ehbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = qgbVar2.h;
                        if (chat != null) {
                            int i7 = fhb.T1;
                            ehbVar.a(fhbVar.E0(chat), chat);
                        }
                    }
                }
                if (!qgbVar2.k && !qgbVar2.l) {
                    z2 = false;
                }
                ehbVar.c(z2, false);
                ehbVar.setDivider(z);
                ehbVar.setRedCheckbox(qgbVar2.m);
                ehbVar.w = fhbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                } else if (i5 == -1) {
                    if (qgbVar2.o > 0) {
                        td9 td9Var = this.h;
                        if (td9Var != null && td9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + ahbVar.U;
                        } else {
                            i3 = pl.q.y;
                        }
                        i2 = Math.max(i3 - qgbVar2.o, pl.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = qgbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (pl.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new ge9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new ge9(-1, Math.min(pl.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    pgb pgbVar = (pgb) view;
                    CharSequence charSequence = qgbVar2.e;
                    CharSequence charSequence2 = qgbVar2.f;
                    pgbVar.a.setText(charSequence);
                    pgbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    pgb pgbVar2 = (pgb) view;
                    pgbVar2.a.setText(qgbVar2.e);
                    pgbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((gab) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    tsb tsbVar = (tsb) view;
                    if (qgbVar2.e == null) {
                        tsbVar.setFixedSize(12);
                        tsbVar.setText(null);
                        return;
                    }
                    tsbVar.setFixedSize(0);
                    tsbVar.setText(qgbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = qgbVar2.c;
                    if (b2 == 0) {
                        ((dsb) view).l(qgbVar2.e, fhbVar.s1, z);
                    } else if (b2 == 1) {
                        ((dsb) view).l(qgbVar2.e, fhbVar.t1, z);
                    } else if (b2 == 2) {
                        ((dsb) view).l(qgbVar2.e, fhbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = qgbVar2.d;
                    if (bitmapDrawable != null) {
                        ((dsb) view).v(qgbVar2.e, bitmapDrawable, z);
                    } else {
                        ((dsb) view).q(qgbVar2.e, qgbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((pj5) view).setText(qgbVar2.e);
                } else if (i5 == 10) {
                    int i8 = fhb.T1;
                    int f2 = (int) kh7.s1(fhbVar.a).n4.S1.f();
                    int[] a = gua.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(fhbVar.x1, f2, 0);
                    rla rlaVar = new rla((byte) 18);
                    fua fuaVar = new fua();
                    fuaVar.c = a;
                    fuaVar.d = (byte) 20;
                    fuaVar.e = rlaVar;
                    ((gua) view).d(j, fuaVar, new pw9(this, (byte) 16));
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View dsbVar;
        gab gabVar;
        Context context = this.d;
        if (i == -1) {
            gabVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            gabVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            gabVar = view2;
        } else {
            hvb hvbVar = this.e;
            if (i == 3) {
                gabVar = new ehb(context, hvbVar);
            } else if (i == 4) {
                gabVar = new pgb(hvbVar, context, true);
            } else if (i == 11) {
                gabVar = new pgb(hvbVar, context, false);
            } else if (i == 8) {
                View pj5Var = new pj5(context, hvbVar);
                jwb.h(lvb.h5, hvbVar, pj5Var);
                gabVar = pj5Var;
            } else if (i == 5) {
                gab gabVar2 = new gab(context, null, 1, hvbVar);
                gabVar2.d.setText(ag6.M0(2131747845, null));
                gabVar2.e.setText(ag6.M0(2131745479, null));
                gabVar2.a.setTranslationY(pl.M(24.0f));
                gabVar = gabVar2;
            } else if (i == 6) {
                View tsbVar = new tsb(context, hvbVar);
                tsbVar.setBackgroundColor(-15921907);
                gabVar = tsbVar;
            } else {
                if (i == 7) {
                    dsbVar = new dsb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    dsbVar = new dsb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    gabVar = new gua(context, hvbVar);
                } else {
                    gabVar = new h82(context, (byte) 26);
                }
                gabVar = dsbVar;
            }
        }
        return new ue9(gabVar);
    }
}
