package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class wu2 extends g99 {
    public ArrayList E;
    public final boolean F;
    public byte G;
    public final boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float N;
    public final Context s;
    public final int w;
    public final boolean x;
    public final ej6 y;
    public final int r = pdc.t0;
    public float M = 1.0f;
    public final ArrayList O = new ArrayList();

    public wu2(Context context, int i, boolean z, ej6 ej6Var, int i2) {
        boolean z2;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = ej6Var;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.F = z2;
        this.H = i2 == 2;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList;
        if (this.G != 2 && !this.J) {
            int i2 = this.w;
            int i3 = this.r;
            if (i2 == 2) {
                arrayList = uv2.r(i3).k0;
            } else {
                arrayList = uv2.r(i3).i0;
            }
            int S = S(i);
            if (S == -1) {
                S = arrayList.size() - 1;
            }
            if (i2 != 0 && !this.F) {
                if (S >= 0 && S < arrayList.size()) {
                    return (String) arrayList.get(S);
                }
                return null;
            } else if (S > 0 && S <= arrayList.size()) {
                return (String) arrayList.get(S - 1);
            } else {
                return null;
            }
        }
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override
    public final int M(int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu2.M(int):int");
    }

    @Override
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.L;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < uv2.r(i4).b0.size()) {
            return uv2.r(i4).b0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        uv2 r = uv2.r(i4);
        if (i5 == 2) {
            hashMap = r.j0;
            arrayList = uv2.r(i4).k0;
        } else {
            hashMap = r.h0;
            arrayList = uv2.r(i4).i0;
        }
        if (i5 != 0 && !this.F) {
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
                if (i2 < arrayList2.size()) {
                    return ce7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
                }
                return null;
            }
            return null;
        } else if (i != 0) {
            if (this.G == 2) {
                if (i == 1) {
                    if (i2 < this.E.size()) {
                        return ce7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.E.get(i2)).user_id));
                    }
                    return null;
                }
            } else {
                int i6 = i - 1;
                if (i6 < arrayList.size()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                    if (i2 < arrayList3.size()) {
                        return ce7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                    }
                    return null;
                }
            }
            if (this.x && i2 >= 0 && i2 < uv2.r(i4).b0.size()) {
                return uv2.r(i4).b0.get(i2);
            }
            return null;
        } else {
            return null;
        }
    }

    @Override
    public final int P(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu2.P(int, int):int");
    }

    @Override
    public final View T(int i, View view) {
        ArrayList arrayList;
        int i2 = this.w;
        int i3 = this.r;
        uv2.r(i3);
        uv2 r = uv2.r(i3);
        if (i2 == 2) {
            arrayList = r.k0;
        } else {
            arrayList = r.i0;
        }
        View view2 = view;
        if (view == null) {
            ?? frameLayout = new FrameLayout(this.s);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(gl.M(76.0f), gl.M(64.0f)));
            TextView textView = new TextView(frameLayout.getContext());
            frameLayout.a = textView;
            ks2.t(textView, 1, 22.0f);
            nrb.X(textView, pqb.B6, null);
            textView.setGravity(17);
            frameLayout.addView(textView, que.d(-1, -1.0f, 119, 12.0f, 0.0f, 0.0f, 0.0f));
            this.O.add(frameLayout);
            view2 = frameLayout;
        }
        v36 v36Var = (v36) view2;
        float f = this.N;
        if (f > 0.0f) {
            v36Var.setLetterTextSize(f);
        }
        v36Var.setLetterProgress(this.M);
        if (this.G != 2 && !this.I && !this.J) {
            if (i2 != 0 && !this.F) {
                if (i < arrayList.size()) {
                    v36Var.setLetter((String) arrayList.get(i));
                    return view2;
                }
                v36Var.setLetter("");
                return view2;
            } else if (i == 0) {
                v36Var.setLetter("");
                return view2;
            } else {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    v36Var.setLetter((String) arrayList.get(i4));
                    return view2;
                }
                v36Var.setLetter("");
                return view2;
            }
        }
        v36Var.setLetter("");
        return view2;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.L) {
            if (i != 1 || i2 <= 1) {
                return false;
            }
        } else {
            int i3 = this.r;
            int i4 = this.w;
            uv2 r = uv2.r(i3);
            if (i4 == 2) {
                hashMap = r.j0;
                arrayList = uv2.r(i3).k0;
            } else {
                hashMap = r.h0;
                arrayList = uv2.r(i3).i0;
            }
            boolean z = this.F;
            if (i4 != 0 && !z) {
                if (this.J || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
                    return false;
                }
            } else if (i == 0) {
                if (z) {
                    if (i2 >= 1) {
                        return false;
                    }
                } else if (this.x) {
                    if (i2 >= 2) {
                        return false;
                    }
                } else if (i2 >= 3) {
                    return false;
                }
            } else if (!this.J) {
                if (this.G == 2) {
                    if (i == 1 && i2 >= this.E.size()) {
                        return false;
                    }
                } else {
                    int i5 = i - 1;
                    if (i5 < arrayList.size() && i2 >= ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        float f;
        int i4 = na9Var.f;
        View view = na9Var.a;
        int i5 = 7;
        boolean z = this.F;
        int i6 = this.r;
        boolean z2 = true;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 4) {
                        if (i4 != 7) {
                            if (i4 == 8) {
                                mu5 mu5Var = (mu5) view;
                                int i7 = i2 - 2;
                                if (i7 >= 0 && i7 < uv2.r(i6).b0.size()) {
                                    mu5Var.a((rv2) uv2.r(i6).b0.get(i7), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        kg5 kg5Var = (kg5) view;
                        if (this.L && i2 == 1 && i == 1) {
                            kg5Var.setText(sc6.M0(2131748897, null));
                            return;
                        } else if (this.G == 1) {
                            kg5Var.setText(sc6.M0(2131745004, null));
                            return;
                        } else {
                            kg5Var.setText(sc6.M0(2131745005, null));
                            return;
                        }
                    }
                    if (!this.K) {
                        f = 96.0f;
                    } else {
                        f = 25.0f;
                    }
                    view.setPadding(0, gl.M(f), 0, gl.M(18.0f));
                    return;
                }
                m65 m65Var = (m65) view;
                byte b = this.G;
                if (b == 0) {
                    m65Var.setText(sc6.M0(2131751737, null));
                    return;
                } else if (b == 1) {
                    m65Var.setText(sc6.M0(2131745004, null));
                    return;
                } else {
                    m65Var.setText(sc6.M0(2131745005, null));
                    return;
                }
            }
            hnb hnbVar = (hnb) view;
            boolean z3 = this.x;
            if (!z3 && z) {
                int i8 = pqb.Zl;
                hnbVar.g(i8, i8);
            } else {
                int i9 = pqb.G6;
                hnbVar.g(i9, i9);
            }
            if (i == 0) {
                if (z3) {
                    if (i2 == 0) {
                        hnbVar.r(sc6.M0(2131748897, null), "", false, 2131232730, -14899731, -15431455, false);
                        return;
                    } else if (i2 == 1) {
                        hnbVar.r(sc6.M0(2131746088, null), "", false, 2131232719, -11154873, -14175180, false);
                        return;
                    } else {
                        return;
                    }
                } else if (z) {
                    if (this.H) {
                        hnbVar.o(2131232212, sc6.M0(2131752366, null), false);
                        return;
                    } else {
                        hnbVar.o(2131232212, sc6.M0(2131748856, null), false);
                        return;
                    }
                } else if (i2 == 0) {
                    hnbVar.r(sc6.M0(2131748019, null), "", false, 2131232729, -14899731, -15431455, false);
                    return;
                } else if (i2 == 1) {
                    hnbVar.r(sc6.M0(2131748032, null), "", false, 2131232720, -11154873, -14175180, false);
                    return;
                } else {
                    return;
                }
            }
            rv2 rv2Var = (rv2) uv2.r(i6).b0.get(i2);
            String str = rv2Var.i;
            if (str != null) {
                String str2 = rv2Var.j;
                if (str2 != null) {
                    hnbVar.k(rv2Var.i + " " + rv2Var.j, false);
                    return;
                } else if (str2 == null) {
                    hnbVar.k(str, false);
                    return;
                }
            }
            hnbVar.k(rv2Var.j, false);
            return;
        }
        mdc mdcVar = (mdc) view;
        mdcVar.U.a = false;
        if (this.G != 2 && !this.I) {
            i5 = 58;
        }
        mdcVar.b(i5, 1);
        if (this.G == 2) {
            arrayList2 = this.E;
        } else {
            int i10 = this.w;
            uv2 r = uv2.r(i6);
            if (i10 == 2) {
                hashMap = r.j0;
                arrayList = uv2.r(i6).k0;
            } else {
                hashMap = r.h0;
                arrayList = uv2.r(i6).i0;
            }
            if (i10 != 0 && !z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - i3));
        }
        TLRPC.User X1 = ce7.s1(i6).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
        mdcVar.d(X1, null, null, false);
        if (this.y.h(X1.id) < 0) {
            z2 = false;
        }
        mdcVar.c(z2, false);
    }

    public final void Y(int i, boolean z) {
        this.G = i;
        if (i == 2) {
            if (this.E == null || z) {
                int i2 = this.r;
                this.E = new ArrayList(uv2.r(i2).f0);
                long j = pdc.h(i2).n;
                int size = this.E.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((TLRPC.TL_contact) this.E.get(i3)).user_id == j) {
                        this.E.remove(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            Z();
            return;
        }
        f();
    }

    public final void Z() {
        int i = this.r;
        if (this.E == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.E, new vu2(ce7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                if (i != 8) {
                                    if (i != 9) {
                                        view = new efa(context, (ck9) null);
                                    } else {
                                        View z62Var = new z62(context, (byte) 5);
                                        z62Var.setId(9);
                                        z62Var.setTag(-33024);
                                        view = z62Var;
                                    }
                                } else {
                                    view = new mu5(context, false);
                                }
                            } else {
                                view = new kg5(this.s, pqb.L6, 21, 14, 5, false, false, null);
                            }
                        } else {
                            FrameLayout stVar = new st(this, context, viewGroup, (byte) 9);
                            stVar.addView(new vv2(context), que.e(-1, -2, 17));
                            stVar.setLayoutParams(new z99(-1, -2));
                            stVar.setTag(-33024);
                            view = stVar;
                        }
                    } else {
                        View rp3Var = new rp3(context, null);
                        float f2 = 72.0f;
                        if (sc6.a0) {
                            f = 28.0f;
                        } else {
                            f = 72.0f;
                        }
                        int M = gl.M(f);
                        int M2 = gl.M(8.0f);
                        if (!sc6.a0) {
                            f2 = 28.0f;
                        }
                        rp3Var.setPadding(M, M2, gl.M(f2), gl.M(8.0f));
                        view = rp3Var;
                    }
                } else {
                    view = new m65(context, null);
                }
            } else {
                view = new hnb(context);
            }
        } else {
            mdc mdcVar = new mdc(context, 58, 1, false);
            mdcVar.setCallCellStyle(58);
            view = mdcVar;
        }
        return new na9(view);
    }
}
