package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ys extends bc9 {
    public final byte a;
    public final Object b;

    public ys(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        r77 r77Var;
        float[] fArr;
        float[] fArr2;
        int i;
        int U;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        int i5 = 2;
        int i6 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ct ctVar = (ct) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = pm.M(18.0f);
                }
                if (b2 == ctVar.getAdapter().b() - 1) {
                    rect.right = pm.M(18.0f);
                    return;
                }
                int b3 = ctVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((ctVar.getWidth() - pm.M(36.0f)) - (pm.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = pm.M(24.0f);
                    return;
                }
            case 1:
                tv tvVar = ((uv) obj).w;
                rect.bottom = 0;
                if (view instanceof kw) {
                    r77Var = (r77) tvVar.b.get(((kw) view).R);
                } else if (view instanceof cx) {
                    r77Var = (r77) tvVar.b.get(((cx) view).P);
                } else {
                    r77Var = null;
                }
                if (r77Var != null && r77Var.m != null) {
                    Point point = pm.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int i7 = 0;
                    int i8 = 0;
                    while (true) {
                        if (i7 < r77Var.m.length) {
                            i8 += (int) Math.ceil(fArr[i7] * max);
                            i7++;
                        } else {
                            int N = (pm.N(11.0f) * (r77Var.d - r77Var.c)) + i8;
                            int size = tvVar.a.size();
                            while (true) {
                                if (i6 < size) {
                                    r77 r77Var2 = (r77) tvVar.a.get(i6);
                                    byte b4 = r77Var2.c;
                                    byte b5 = r77Var.c;
                                    if (b4 == b5 && ((r77Var2.a != r77Var.a || r77Var2.b != r77Var.b || b4 != b5 || r77Var2.d != r77Var.d) && b4 == b5)) {
                                        N = dd8.e(4.0f, (int) Math.ceil(max * r77Var2.f), N);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            rect.bottom = -N;
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 2:
                qs0 qs0Var = (qs0) obj;
                if (view instanceof wla) {
                    qs0Var.a((wla) view);
                    int i9 = qs0Var.f.b;
                    rect.set(0, 0, i9, i9);
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            case 3:
                wu1 wu1Var = (wu1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if ((view instanceof wl1) && oia.B0) {
                    int M = pm.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    return;
                } else if (view instanceof hc2) {
                    hc2 hc2Var = (hc2) view;
                    if (oia.B0 && wu1Var.H0 != null) {
                        wu1Var.kd(hc2Var, RecyclerView.U(view) - wu1Var.H0.N);
                    }
                    rect.top = hc2Var.getCompactMessageSpacing();
                    u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ArrayList arrayList = currentMessagesGroup.e;
                        r77 currentPosition = hc2Var.getCurrentPosition();
                        if (currentPosition != null && currentPosition.m != null) {
                            Point point2 = pm.q;
                            float max2 = Math.max(point2.x, point2.y) * 0.5f;
                            int extraInsetHeight = hc2Var.getExtraInsetHeight();
                            int i10 = 0;
                            while (true) {
                                if (i10 < currentPosition.m.length) {
                                    extraInsetHeight += (int) Math.ceil(fArr2[i10] * max2);
                                    i10++;
                                } else {
                                    int round = (Math.round(pm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                    int size2 = arrayList.size();
                                    while (true) {
                                        if (i6 < size2) {
                                            r77 r77Var3 = (r77) arrayList.get(i6);
                                            byte b6 = r77Var3.c;
                                            byte b7 = currentPosition.c;
                                            if (b6 == b7 && ((r77Var3.a != currentPosition.a || r77Var3.b != currentPosition.b || b6 != b7 || r77Var3.d != currentPosition.d) && b6 == b7)) {
                                                round = dd8.e(4.0f, (int) Math.ceil(max2 * r77Var3.f), round);
                                            } else {
                                                i6++;
                                            }
                                        }
                                    }
                                    rect.bottom = -round;
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 4:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = pm.M(4.0f);
                    return;
                }
                return;
            case 5:
                xo3 xo3Var = (xo3) obj;
                if (xo3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) xo3Var.J0;
                    return;
                }
                return;
            case 6:
                if (!((oy3) obj).e.C1(RecyclerView.U(view))) {
                    i6 = pm.M(4.0f);
                }
                rect.right = i6;
                rect.bottom = pm.M(4.0f);
                return;
            case 7:
                boolean z5 = view instanceof k04;
                mx mxVar = ((l04) obj).p1;
                if (z5) {
                    rect.left = -mxVar.getPaddingLeft();
                    rect.right = -mxVar.getPaddingRight();
                    return;
                }
                mxVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = pm.M(14.0f);
                    return;
                }
                return;
            case 8:
                o12 o12Var = (o12) obj;
                int i11 = o12Var.b;
                if ((view.getLayoutParams() instanceof ua5) && ((ua5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = o12Var.b;
                }
                rect.set(0, 0, i11, i);
                return;
            case 9:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    md5 md5Var = ((rd5) obj).H1;
                    int i12 = md5Var.K;
                    if (U2 >= i12 && U2 < md5Var.L) {
                        int i13 = U2 - i12;
                        if (rd5.t5) {
                            i5 = 6;
                        }
                        int i14 = i13 % i5;
                        if (i14 == 0) {
                            rect.right = pm.M(2.0f);
                            return;
                        } else if (i14 == i5 - 1) {
                            rect.left = pm.M(2.0f);
                            return;
                        } else {
                            rect.left = pm.M(1.0f);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 10:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                cc9 layoutManager = recyclerView.getLayoutManager();
                l57 l57Var = ((k57) obj).m3;
                if (layoutManager == l57Var.d && (U = RecyclerView.U(view)) != 0 && !l57Var.f.N()) {
                    if (l57Var.f.I() == null && l57Var.f.Y == null) {
                        rect.top = pm.M(2.0f);
                    } else {
                        U--;
                        g57 g57Var = l57Var.d;
                        g57Var.z1();
                        if (U > g57Var.U) {
                            rect.top = pm.M(2.0f);
                        }
                    }
                    if (!l57Var.d.C1(U)) {
                        i6 = pm.M(2.0f);
                    }
                    rect.right = i6;
                    return;
                }
                return;
            case 11:
                if (RecyclerView.U(view) == ((g97) obj).c.size() - 1) {
                    rect.bottom = pm.M(4.0f);
                    return;
                }
                return;
            case 12:
                super.d(rect, view, recyclerView, oc9Var);
                bm7 bm7Var = (bm7) obj;
                if (RecyclerView.U(view) == bm7Var.W1.size()) {
                    rect.bottom = bm7Var.f2;
                    return;
                }
                return;
            case 13:
                int U3 = RecyclerView.U(view);
                o98 o98Var = (o98) obj;
                int i15 = o98Var.f0;
                if (U3 >= i15) {
                    int i16 = o98Var.j0;
                    if (U3 < i15 + i16) {
                        int i17 = U3 - i15;
                        int i18 = i17 / 3;
                        if (i18 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i18 == (i16 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i19 = i17 % 3;
                        if (i19 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i19 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = pm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = pm.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = pm.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i6 = pm.M(10.0f);
                        }
                        rect.right = i6;
                        return;
                    }
                    return;
                }
                return;
            case 14:
                super.d(rect, view, recyclerView, oc9Var);
                q6a q6aVar = (q6a) obj;
                if (RecyclerView.U(view) == q6aVar.X1.size()) {
                    rect.bottom = q6aVar.j2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, oc9Var);
                qif qifVar = (qif) obj;
                if (RecyclerView.U(view) == qifVar.Z1.size()) {
                    rect.bottom = qifVar.j2;
                    return;
                }
                return;
        }
    }
}
