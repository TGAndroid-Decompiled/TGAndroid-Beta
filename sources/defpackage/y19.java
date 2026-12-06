package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y19 extends be9 {
    public final Context c;
    public final a29 d;

    public y19(a29 a29Var, Context context) {
        this.d = a29Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        a29 a29Var = this.d;
        if (b == a29Var.G) {
            return a29Var.r;
        }
        if (ef9Var.b() == a29Var.Y) {
            return true;
        }
        switch (ef9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return a29Var.r;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        return this.d.a0;
    }

    @Override
    public final int d(int i) {
        a29 a29Var = this.d;
        if (i != a29Var.x && i != a29Var.M && i != a29Var.V && i != a29Var.R) {
            if (i != a29Var.H && i != a29Var.I && i != a29Var.K && i != a29Var.J && i != a29Var.S && i != a29Var.T && i != a29Var.Y) {
                if (i != a29Var.P && i != a29Var.X && i != a29Var.L && i != a29Var.U) {
                    if (i == a29Var.W) {
                        return 3;
                    }
                    if (i != a29Var.N && i != a29Var.O) {
                        if (i == a29Var.y) {
                            return 5;
                        }
                        if (i != a29Var.E && i != a29Var.Z) {
                            if (i == a29Var.F || i == a29Var.G || i == a29Var.Q) {
                                return 7;
                            }
                            return 0;
                        }
                        return 6;
                    }
                    return 4;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        String g0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        a29 a29Var = this.d;
        nvb nvbVar = a29Var.e;
        long j = a29Var.h;
        long j2 = a29Var.f;
        int i9 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                vj5 vj5Var = (vj5) view;
                if (i == a29Var.x) {
                    vj5Var.setText(fg6.M0(2131750428, null));
                    return;
                } else if (i == a29Var.M) {
                    vj5Var.setText(fg6.M0(2131746314, null));
                    return;
                } else if (i == a29Var.V) {
                    vj5Var.setText(fg6.M0(2131747579, null));
                    return;
                } else if (i == a29Var.R) {
                    vj5Var.setText(fg6.M0(2131742873, null));
                    return;
                } else {
                    return;
                }
            case 1:
                iub iubVar = (iub) view;
                String p = xv7.p(j2, j, false);
                i2 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences = qh7.s1(i2).Z3;
                if (i == a29Var.Y) {
                    iubVar.b(fg6.M0(2131745776, null), false);
                    qwb.X(iubVar.getTextView(), svb.q7, nvbVar);
                    return;
                }
                qwb.X(iubVar.getTextView(), svb.G6, nvbVar);
                if (i == a29Var.H) {
                    String string = sharedPreferences.getString(f10.i("sound_", p), fg6.M0(2131744953, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = a29Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = fg6.M0(2131751637, null);
                        } else {
                            g0 = pw7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = fg6.M0(2131747830, null);
                    } else if (string.equals("Default")) {
                        string = fg6.M0(2131744953, null);
                    }
                    iubVar.c(fg6.M0(2131744956, null), string, false, true);
                    return;
                } else if (i == a29Var.S) {
                    String string2 = sharedPreferences.getString(f10.i("ringtone_", p), fg6.M0(2131751557, null));
                    if (string2.equals("NoSound")) {
                        string2 = fg6.M0(2131747830, null);
                    }
                    iubVar.c(fg6.M0(2131742835, null), string2, false, false);
                    return;
                } else if (i == a29Var.I) {
                    int g = ez6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = fg6.M0(2131743211, null);
                            String M03 = fg6.M0(2131745039, null);
                            if (a29Var.J == -1 && a29Var.K == -1) {
                                z2 = false;
                            }
                            iubVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = fg6.M0(2131743211, null);
                            String M05 = fg6.M0(2131743209, null);
                            if (a29Var.J == -1 && a29Var.K == -1) {
                                z2 = false;
                            }
                            iubVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = fg6.M0(2131743211, null);
                            String M07 = fg6.M0(2131748467, null);
                            if (a29Var.J == -1 && a29Var.K == -1) {
                                z2 = false;
                            }
                            iubVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = fg6.M0(2131743211, null);
                    String M09 = fg6.M0(2131743210, null);
                    if (a29Var.J == -1 && a29Var.K == -1) {
                        z2 = false;
                    }
                    iubVar.c(M08, M09, false, z2);
                    return;
                } else if (i == a29Var.K) {
                    int g2 = ez6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747558, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747555, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747557, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747556, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        iubVar.c(fg6.M0(2131747581, null), fg6.M0(2131747554, null), false, false);
                        return;
                    }
                } else if (i == a29Var.J) {
                    int g3 = ez6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = ez6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = fg6.M0(2131744973, null);
                        String M011 = fg6.M0(2131744972, null);
                        if (a29Var.K == -1) {
                            z2 = false;
                        }
                        iubVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = fg6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = fg6.M0(2131744973, null);
                    String a0 = fg6.a0("SmartNotificationsInfo", null, 2131744971, Integer.valueOf(g3), G);
                    if (a29Var.K == -1) {
                        z2 = false;
                    }
                    iubVar.c(M012, a0, false, z2);
                    return;
                } else if (i == a29Var.T) {
                    int g5 = ez6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131745039, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131743209, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131748467, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    iubVar.c(fg6.M0(2131743211, null), fg6.M0(2131743210, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                atb atbVar = (atb) view;
                atbVar.setFixedSize(0);
                if (i == a29Var.P) {
                    atbVar.setText(fg6.M0(2131746313, null));
                    return;
                } else if (i == a29Var.X) {
                    atbVar.setText(fg6.M0(2131747577, null));
                    return;
                } else if (i == a29Var.L) {
                    if (a29Var.K == -1) {
                        atbVar.setText("");
                        return;
                    } else {
                        atbVar.setText(fg6.M0(2131746546, null));
                        return;
                    }
                } else if (i == a29Var.U) {
                    atbVar.setText(fg6.M0(2131742838, null));
                    return;
                } else {
                    return;
                }
            case 3:
                qsb qsbVar = (qsb) view;
                String p2 = xv7.p(j2, j, false);
                i3 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences2 = qh7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = ez6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (ai3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (qsb.f[i10] == i4) {
                            i4 = qsb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                qsbVar.b(i4, fg6.M0(2131747578, null), false);
                return;
            case 4:
                k99 k99Var = (k99) view;
                i5 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences3 = qh7.s1(i5).Z3;
                int g6 = ez6.g("popup_", xv7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (ai3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        g6 = 1;
                    } else {
                        g6 = 2;
                    }
                }
                if (i == a29Var.N) {
                    String M013 = fg6.M0(2131746774, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    k99Var.c(M013, z3, true);
                    k99Var.setTag(1);
                    return;
                } else if (i == a29Var.O) {
                    String M014 = fg6.M0(2131746775, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    k99Var.c(M014, z2, false);
                    k99Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                qic qicVar = (qic) view;
                if (ai3.D(j2)) {
                    i7 = ((e) a29Var).currentAccount;
                    M0 = qh7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) a29Var).currentAccount;
                    M0 = qh7.s1(i6).M0(Long.valueOf(-j2));
                }
                qicVar.a(null, M0);
                return;
            case 6:
                xja xjaVar = (xja) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= a29Var.a0 - 1) {
                    z2 = false;
                }
                if (xjaVar.c != z || xjaVar.d != z2) {
                    xjaVar.c = z;
                    xjaVar.d = z2;
                    int i11 = xjaVar.b;
                    if (i11 == 0) {
                        xjaVar.setBackground(null);
                        return;
                    } else {
                        xjaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                osb osbVar = (osb) view;
                i8 = ((e) a29Var).currentAccount;
                SharedPreferences sharedPreferences4 = qh7.s1(i8).Z3;
                if (i == a29Var.F) {
                    osbVar.f(fg6.M0(2131747599, null), a29Var.r, true);
                    return;
                } else if (i == a29Var.G) {
                    String p3 = xv7.p(j2, j, false);
                    osbVar.f(fg6.M0(2131748281, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == a29Var.Q) {
                    String i12 = f10.i("stories_", xv7.p(j2, j, false));
                    if (a29Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    osbVar.f(fg6.M0(2131744343, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View vj5Var;
        nvb nvbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                vj5Var = new vj5(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 1:
                vj5Var = new iub(0, nvbVar, context);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 2:
                vj5Var = new atb(context, nvbVar);
                break;
            case 3:
                vj5Var = new qsb(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 4:
                vj5Var = new k99(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 5:
                vj5Var = new qic(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
            case 6:
                vj5Var = new xja(context, (to9) null);
                break;
            default:
                vj5Var = new osb(context, nvbVar);
                qwb.h(svb.d6, nvbVar, vj5Var);
                break;
        }
        return ez6.h(vj5Var, vj5Var, -1, -2);
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        View view = ef9Var.a;
        a29 a29Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            osb osbVar = (osb) view;
                            if (ef9Var.b() == a29Var.G) {
                                osbVar.e(null, a29Var.r);
                                return;
                            } else if (ef9Var.b() == a29Var.Q) {
                                osbVar.e(null, a29Var.r);
                                return;
                            } else {
                                osbVar.e(null, true);
                                return;
                            }
                        }
                        ((k99) view).b(null, a29Var.r);
                        return;
                    }
                    ((qsb) view).a(null, a29Var.r);
                    return;
                }
                ((atb) view).c(null, a29Var.r);
                return;
            }
            iub iubVar = (iub) view;
            if (ef9Var.b() == a29Var.Y) {
                iubVar.a(null, true);
                return;
            } else {
                iubVar.a(null, a29Var.r);
                return;
            }
        }
        ((vj5) view).a(null, a29Var.r);
    }
}
