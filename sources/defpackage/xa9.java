package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xa9 extends an9 {
    public final Context c;
    public final za9 d;

    public xa9(za9 za9Var, Context context) {
        this.d = za9Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        za9 za9Var = this.d;
        if (b == za9Var.J) {
            return za9Var.r;
        }
        if (co9Var.b() == za9Var.b0) {
            return true;
        }
        switch (co9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return za9Var.r;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        return this.d.d0;
    }

    @Override
    public final int d(int i) {
        za9 za9Var = this.d;
        if (i != za9Var.x && i != za9Var.P && i != za9Var.Y && i != za9Var.U) {
            if (i != za9Var.K && i != za9Var.L && i != za9Var.N && i != za9Var.M && i != za9Var.V && i != za9Var.W && i != za9Var.b0) {
                if (i != za9Var.S && i != za9Var.a0 && i != za9Var.O && i != za9Var.X) {
                    if (i == za9Var.Z) {
                        return 3;
                    }
                    if (i != za9Var.Q && i != za9Var.R) {
                        if (i == za9Var.y) {
                            return 5;
                        }
                        if (i != za9Var.H && i != za9Var.c0) {
                            if (i == za9Var.I || i == za9Var.J || i == za9Var.T) {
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
    public final void t(co9 co9Var, int i) {
        int i2;
        String n0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        za9 za9Var = this.d;
        f6c f6cVar = za9Var.e;
        long j = za9Var.h;
        long j2 = za9Var.f;
        int i9 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                qq5 qq5Var = (qq5) view;
                if (i == za9Var.x) {
                    qq5Var.setText(on6.M0(2131750401, null));
                    return;
                } else if (i == za9Var.P) {
                    qq5Var.setText(on6.M0(2131746245, null));
                    return;
                } else if (i == za9Var.Y) {
                    qq5Var.setText(on6.M0(2131747510, null));
                    return;
                } else if (i == za9Var.U) {
                    qq5Var.setText(on6.M0(2131742797, null));
                    return;
                } else {
                    return;
                }
            case 1:
                z4c z4cVar = (z4c) view;
                String p = t38.p(j2, j, false);
                i2 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences = ep7.s1(i2).c4;
                if (i == za9Var.b0) {
                    z4cVar.b(on6.M0(2131745707, null), false);
                    m7c.X(z4cVar.getTextView(), j6c.k7, f6cVar);
                    return;
                }
                m7c.X(z4cVar.getTextView(), j6c.A6, f6cVar);
                if (i == za9Var.K) {
                    String string = sharedPreferences.getString(y40.i("sound_", p), on6.M0(2131744878, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = za9Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            n0 = on6.M0(2131751638, null);
                        } else {
                            n0 = l48.n0(c, c.file_name_fixed);
                        }
                        string = n0;
                    } else if (string.equals("NoSound")) {
                        string = on6.M0(2131747761, null);
                    } else if (string.equals("Default")) {
                        string = on6.M0(2131744878, null);
                    }
                    z4cVar.c(on6.M0(2131744881, null), string, false, true);
                    return;
                } else if (i == za9Var.V) {
                    String string2 = sharedPreferences.getString(y40.i("ringtone_", p), on6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = on6.M0(2131747761, null);
                    }
                    z4cVar.c(on6.M0(2131742759, null), string2, false, false);
                    return;
                } else if (i == za9Var.L) {
                    int f = ny6.f("vibrate_", p, sharedPreferences, 0);
                    if (f != 0 && f != 4) {
                        if (f == 1) {
                            String M02 = on6.M0(2131743136, null);
                            String M03 = on6.M0(2131744964, null);
                            if (za9Var.M == -1 && za9Var.N == -1) {
                                z2 = false;
                            }
                            z4cVar.c(M02, M03, false, z2);
                            return;
                        } else if (f == 2) {
                            String M04 = on6.M0(2131743136, null);
                            String M05 = on6.M0(2131743134, null);
                            if (za9Var.M == -1 && za9Var.N == -1) {
                                z2 = false;
                            }
                            z4cVar.c(M04, M05, false, z2);
                            return;
                        } else if (f == 3) {
                            String M06 = on6.M0(2131743136, null);
                            String M07 = on6.M0(2131748405, null);
                            if (za9Var.M == -1 && za9Var.N == -1) {
                                z2 = false;
                            }
                            z4cVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = on6.M0(2131743136, null);
                    String M09 = on6.M0(2131743135, null);
                    if (za9Var.M == -1 && za9Var.N == -1) {
                        z2 = false;
                    }
                    z4cVar.c(M08, M09, false, z2);
                    return;
                } else if (i == za9Var.N) {
                    int f2 = ny6.f("priority_", p, sharedPreferences, 3);
                    if (f2 == 0) {
                        z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747489, null), false, false);
                        return;
                    } else if (f2 != 1 && f2 != 2) {
                        if (f2 == 3) {
                            z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747486, null), false, false);
                            return;
                        } else if (f2 == 4) {
                            z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747488, null), false, false);
                            return;
                        } else if (f2 == 5) {
                            z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747487, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747485, null), false, false);
                        return;
                    }
                } else if (i == za9Var.M) {
                    int f3 = ny6.f("smart_max_count_", p, sharedPreferences, 2);
                    int f4 = ny6.f("smart_delay_", p, sharedPreferences, 180);
                    if (f3 == 0) {
                        String M010 = on6.M0(2131744898, null);
                        String M011 = on6.M0(2131744897, null);
                        if (za9Var.N == -1) {
                            z2 = false;
                        }
                        z4cVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = on6.G(f4 / 60, "Minutes", new Object[0]);
                    String M012 = on6.M0(2131744898, null);
                    String a0 = on6.a0("SmartNotificationsInfo", null, 2131744896, Integer.valueOf(f3), G);
                    if (za9Var.N == -1) {
                        z2 = false;
                    }
                    z4cVar.c(M012, a0, false, z2);
                    return;
                } else if (i == za9Var.W) {
                    int f5 = ny6.f("calls_vibrate_", p, sharedPreferences, 0);
                    if (f5 != 0 && f5 != 4) {
                        if (f5 == 1) {
                            z4cVar.c(on6.M0(2131743136, null), on6.M0(2131744964, null), false, true);
                            return;
                        } else if (f5 == 2) {
                            z4cVar.c(on6.M0(2131743136, null), on6.M0(2131743134, null), false, true);
                            return;
                        } else if (f5 == 3) {
                            z4cVar.c(on6.M0(2131743136, null), on6.M0(2131748405, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    z4cVar.c(on6.M0(2131743136, null), on6.M0(2131743135, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                r3c r3cVar = (r3c) view;
                r3cVar.setFixedSize(0);
                if (i == za9Var.S) {
                    r3cVar.setText(on6.M0(2131746244, null));
                    return;
                } else if (i == za9Var.a0) {
                    r3cVar.setText(on6.M0(2131747508, null));
                    return;
                } else if (i == za9Var.O) {
                    if (za9Var.N == -1) {
                        r3cVar.setText("");
                        return;
                    } else {
                        r3cVar.setText(on6.M0(2131746477, null));
                        return;
                    }
                } else if (i == za9Var.X) {
                    r3cVar.setText(on6.M0(2131742762, null));
                    return;
                } else {
                    return;
                }
            case 3:
                h3c h3cVar = (h3c) view;
                String p2 = t38.p(j2, j, false);
                i3 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences2 = ep7.s1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = ny6.f("color_", p2, sharedPreferences2, -16776961);
                } else if (gl3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (h3c.f[i10] == i4) {
                            i4 = h3c.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                h3cVar.b(i4, on6.M0(2131747509, null), false);
                return;
            case 4:
                ii9 ii9Var = (ii9) view;
                i5 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences3 = ep7.s1(i5).c4;
                int f6 = ny6.f("popup_", t38.p(j2, j, false), sharedPreferences3, 0);
                if (f6 == 0) {
                    if (gl3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        f6 = 1;
                    } else {
                        f6 = 2;
                    }
                }
                if (i == za9Var.Q) {
                    String M013 = on6.M0(2131746705, null);
                    if (f6 == 1) {
                        z3 = true;
                    }
                    ii9Var.c(M013, z3, true);
                    ii9Var.setTag(1);
                    return;
                } else if (i == za9Var.R) {
                    String M014 = on6.M0(2131746706, null);
                    if (f6 != 2) {
                        z2 = false;
                    }
                    ii9Var.c(M014, z2, false);
                    ii9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                vtc vtcVar = (vtc) view;
                if (gl3.D(j2)) {
                    i7 = ((e) za9Var).currentAccount;
                    M0 = ep7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) za9Var).currentAccount;
                    M0 = ep7.s1(i6).M0(Long.valueOf(-j2));
                }
                vtcVar.a(null, M0);
                return;
            case 6:
                aua auaVar = (aua) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= za9Var.d0 - 1) {
                    z2 = false;
                }
                if (auaVar.c != z || auaVar.d != z2) {
                    auaVar.c = z;
                    auaVar.d = z2;
                    int i11 = auaVar.b;
                    if (i11 == 0) {
                        auaVar.setBackground(null);
                        return;
                    } else {
                        auaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                f3c f3cVar = (f3c) view;
                i8 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences4 = ep7.s1(i8).c4;
                if (i == za9Var.I) {
                    f3cVar.f(on6.M0(2131747530, null), za9Var.r, true);
                    return;
                } else if (i == za9Var.J) {
                    String p3 = t38.p(j2, j, false);
                    f3cVar.f(on6.M0(2131748219, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == za9Var.T) {
                    String i12 = y40.i("stories_", t38.p(j2, j, false));
                    if (za9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    f3cVar.f(on6.M0(2131744268, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View qq5Var;
        f6c f6cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                qq5Var = new qq5(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 1:
                qq5Var = new z4c(0, f6cVar, context);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 2:
                qq5Var = new r3c(context, f6cVar);
                break;
            case 3:
                qq5Var = new h3c(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 4:
                qq5Var = new ii9(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 5:
                qq5Var = new vtc(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 6:
                qq5Var = new aua(context, (le9) null);
                break;
            default:
                qq5Var = new f3c(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
        }
        return ny6.g(qq5Var, qq5Var, -1, -2);
    }

    @Override
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        View view = co9Var.a;
        za9 za9Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            f3c f3cVar = (f3c) view;
                            if (co9Var.b() == za9Var.J) {
                                f3cVar.e(null, za9Var.r);
                                return;
                            } else if (co9Var.b() == za9Var.T) {
                                f3cVar.e(null, za9Var.r);
                                return;
                            } else {
                                f3cVar.e(null, true);
                                return;
                            }
                        }
                        ((ii9) view).b(null, za9Var.r);
                        return;
                    }
                    ((h3c) view).a(null, za9Var.r);
                    return;
                }
                ((r3c) view).c(null, za9Var.r);
                return;
            }
            z4c z4cVar = (z4c) view;
            if (co9Var.b() == za9Var.b0) {
                z4cVar.a(null, true);
                return;
            } else {
                z4cVar.a(null, za9Var.r);
                return;
            }
        }
        ((qq5) view).a(null, za9Var.r);
    }
}
