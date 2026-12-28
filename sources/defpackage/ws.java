package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ws extends uf9 {
    public final byte a;
    public final Object b;

    public ws(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        float[] fArr;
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
                at atVar = (at) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = nm.M(18.0f);
                }
                if (b2 == atVar.getAdapter().b() - 1) {
                    rect.right = nm.M(18.0f);
                    return;
                }
                int b3 = atVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((atVar.getWidth() - nm.M(36.0f)) - (nm.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = nm.M(24.0f);
                    return;
                }
            case 1:
                bt0 bt0Var = (bt0) obj;
                if (view instanceof xqa) {
                    bt0Var.a((xqa) view);
                    int i7 = bt0Var.f.b;
                    rect.set(0, 0, i7, i7);
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            case 2:
                yv1 yv1Var = (yv1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if ((view instanceof om1) && fna.B0) {
                    int M = nm.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    return;
                } else if (view instanceof od2) {
                    od2 od2Var = (od2) view;
                    if (fna.B0 && yv1Var.H0 != null) {
                        yv1Var.id(od2Var, RecyclerView.U(view) - yv1Var.H0.N);
                    }
                    rect.top = od2Var.getCompactMessageSpacing();
                    ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ArrayList arrayList = currentMessagesGroup.e;
                        oa7 currentPosition = od2Var.getCurrentPosition();
                        if (currentPosition != null && currentPosition.m != null) {
                            Point point = nm.q;
                            float max = Math.max(point.x, point.y) * 0.5f;
                            int extraInsetHeight = od2Var.getExtraInsetHeight();
                            int i8 = 0;
                            while (true) {
                                if (i8 < currentPosition.m.length) {
                                    extraInsetHeight += (int) Math.ceil(fArr[i8] * max);
                                    i8++;
                                } else {
                                    int round = (Math.round(nm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                    int size = arrayList.size();
                                    while (true) {
                                        if (i6 < size) {
                                            oa7 oa7Var = (oa7) arrayList.get(i6);
                                            byte b4 = oa7Var.c;
                                            byte b5 = currentPosition.c;
                                            if (b4 == b5 && ((oa7Var.a != currentPosition.a || oa7Var.b != currentPosition.b || b4 != b5 || oa7Var.d != currentPosition.d) && b4 == b5)) {
                                                round = g59.f(4.0f, (int) Math.ceil(max * oa7Var.f), round);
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
            case 3:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = nm.M(4.0f);
                    return;
                }
                return;
            case 4:
                mq3 mq3Var = (mq3) obj;
                if (mq3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) mq3Var.J0;
                    return;
                }
                return;
            case 5:
                if (!((e04) obj).e.C1(RecyclerView.U(view))) {
                    i6 = nm.M(4.0f);
                }
                rect.right = i6;
                rect.bottom = nm.M(4.0f);
                return;
            case 6:
                boolean z5 = view instanceof d24;
                qx qxVar = ((e24) obj).p1;
                if (z5) {
                    rect.left = -qxVar.getPaddingLeft();
                    rect.right = -qxVar.getPaddingRight();
                    return;
                }
                qxVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = nm.M(14.0f);
                    return;
                }
                return;
            case 7:
                r22 r22Var = (r22) obj;
                int i9 = r22Var.b;
                if ((view.getLayoutParams() instanceof md5) && ((md5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = r22Var.b;
                }
                rect.set(0, 0, i9, i);
                return;
            case 8:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    hg5 hg5Var = ((mg5) obj).H1;
                    int i10 = hg5Var.K;
                    if (U2 >= i10 && U2 < hg5Var.L) {
                        int i11 = U2 - i10;
                        if (mg5.t5) {
                            i5 = 6;
                        }
                        int i12 = i11 % i5;
                        if (i12 == 0) {
                            rect.right = nm.M(2.0f);
                            return;
                        } else if (i12 == i5 - 1) {
                            rect.left = nm.M(2.0f);
                            return;
                        } else {
                            rect.left = nm.M(1.0f);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                vf9 layoutManager = recyclerView.getLayoutManager();
                f87 f87Var = ((e87) obj).m3;
                if (layoutManager == f87Var.d && (U = RecyclerView.U(view)) != 0 && !f87Var.f.N()) {
                    if (f87Var.f.I() == null && f87Var.f.Y == null) {
                        rect.top = nm.M(2.0f);
                    } else {
                        U--;
                        a87 a87Var = f87Var.d;
                        a87Var.z1();
                        if (U > a87Var.U) {
                            rect.top = nm.M(2.0f);
                        }
                    }
                    if (!f87Var.d.C1(U)) {
                        i6 = nm.M(2.0f);
                    }
                    rect.right = i6;
                    return;
                }
                return;
            case 10:
                if (RecyclerView.U(view) == ((ec7) obj).c.size() - 1) {
                    rect.bottom = nm.M(4.0f);
                    return;
                }
                return;
            case 11:
                super.d(rect, view, recyclerView, hg9Var);
                cp7 cp7Var = (cp7) obj;
                if (RecyclerView.U(view) == cp7Var.W1.size()) {
                    rect.bottom = cp7Var.f2;
                    return;
                }
                return;
            case 12:
                int U3 = RecyclerView.U(view);
                mc8 mc8Var = (mc8) obj;
                int i13 = mc8Var.f0;
                if (U3 >= i13) {
                    int i14 = mc8Var.j0;
                    if (U3 < i13 + i14) {
                        int i15 = U3 - i13;
                        int i16 = i15 / 3;
                        if (i16 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i16 == (i14 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i17 = i15 % 3;
                        if (i17 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i17 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = nm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = nm.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = nm.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i6 = nm.M(10.0f);
                        }
                        rect.right = i6;
                        return;
                    }
                    return;
                }
                return;
            case 13:
                super.d(rect, view, recyclerView, hg9Var);
                waa waaVar = (waa) obj;
                if (RecyclerView.U(view) == waaVar.X1.size()) {
                    rect.bottom = waaVar.j2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, hg9Var);
                u6f u6fVar = (u6f) obj;
                if (RecyclerView.U(view) == u6fVar.Z1.size()) {
                    rect.bottom = u6fVar.j2;
                    return;
                }
                return;
        }
    }
}
