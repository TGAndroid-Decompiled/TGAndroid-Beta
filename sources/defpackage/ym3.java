package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ym3 extends fp9 {
    public final byte a;

    public ym3(byte b) {
        this.a = b;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        eg2 eg2Var;
        ai7 currentMessagesGroup;
        float[] fArr;
        eg2 eg2Var2;
        ai7 currentMessagesGroup2;
        float[] fArr2;
        eg2 eg2Var3;
        ai7 currentMessagesGroup3;
        float[] fArr3;
        int M;
        int M2;
        int M3;
        int i = 0;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V == 1) {
                    rect.left = cn.M(31.0f) + (-cn.M(85.0f));
                    return;
                } else if (V == 2) {
                    rect.left = cn.M(31.0f) + (-cn.M(85.0f));
                    return;
                } else {
                    return;
                }
            case 1:
                rect.right = cn.M(2.0f);
                return;
            case 2:
                rect.right = cn.M(2.0f);
                return;
            case 3:
                super.d(rect, view, recyclerView, sp9Var);
                int U = RecyclerView.U(view);
                rect.left = cn.M(8.0f);
                if (U == sp9Var.b() - 1) {
                    rect.right = cn.M(10.0f);
                }
                if (U == 0) {
                    rect.left = cn.M(10.0f);
                    return;
                }
                return;
            case 4:
                int M4 = cn.M(4.0f);
                rect.top = 0;
                rect.bottom = M4;
                rect.right = M4;
                rect.left = M4;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    return;
                }
                return;
            case 5:
                int M5 = cn.M(5.0f);
                rect.right = M5;
                rect.bottom = M5;
                return;
            case 6:
                rect.top = cn.M(6.0f);
                return;
            case 7:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup = (eg2Var = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    xh7 currentPosition = eg2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = cn.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = eg2Var.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 < currentPosition.m.length) {
                                extraInsetHeight += (int) Math.ceil(fArr[i2] * max);
                                i2++;
                            } else {
                                int round = (Math.round(cn.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (i < size) {
                                        xh7 xh7Var = (xh7) arrayList.get(i);
                                        byte b = xh7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b == b2 && ((xh7Var.a != currentPosition.a || xh7Var.b != currentPosition.b || b != b2 || xh7Var.d != currentPosition.d) && b == b2)) {
                                            round = dg9.f(4.0f, (int) Math.ceil(max * xh7Var.f), round);
                                        } else {
                                            i++;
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
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup2 = (eg2Var2 = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    xh7 currentPosition2 = eg2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = cn.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = eg2Var2.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 < currentPosition2.m.length) {
                                extraInsetHeight2 += (int) Math.ceil(fArr2[i3] * max2);
                                i3++;
                            } else {
                                int round2 = (Math.round(cn.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (i < size2) {
                                        xh7 xh7Var2 = (xh7) arrayList2.get(i);
                                        byte b3 = xh7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 == b4 && ((xh7Var2.a != currentPosition2.a || xh7Var2.b != currentPosition2.b || b3 != b4 || xh7Var2.d != currentPosition2.d) && b3 == b4)) {
                                            round2 = dg9.f(4.0f, (int) Math.ceil(max2 * xh7Var2.f), round2);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round2;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 9:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup3 = (eg2Var3 = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    xh7 currentPosition3 = eg2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = cn.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = eg2Var3.getExtraInsetHeight();
                        int i4 = 0;
                        while (true) {
                            if (i4 < currentPosition3.m.length) {
                                extraInsetHeight3 += (int) Math.ceil(fArr3[i4] * max3);
                                i4++;
                            } else {
                                int round3 = (Math.round(cn.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (i < size3) {
                                        xh7 xh7Var3 = (xh7) arrayList3.get(i);
                                        byte b5 = xh7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 == b6 && ((xh7Var3.a != currentPosition3.a || xh7Var3.b != currentPosition3.b || b5 != b6 || xh7Var3.d != currentPosition3.d) && b5 == b6)) {
                                            round3 = dg9.f(4.0f, (int) Math.ceil(max3 * xh7Var3.f), round3);
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                rect.bottom = -round3;
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 10:
                if (view.getLayoutParams() instanceof zh5) {
                    zh5 zh5Var = (zh5) view.getLayoutParams();
                    if (zh5Var.f == 1) {
                        int M6 = cn.M(2.3400002f);
                        int i5 = zh5Var.e;
                        rect.left = (i5 * M6) / 3;
                        rect.right = M6 - (((i5 + 1) * M6) / 3);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                eo9 eo9Var = (eo9) recyclerView.W(view);
                if (eo9Var != null) {
                    int b7 = eo9Var.b() % 4;
                    if (b7 == 0) {
                        M = 0;
                    } else {
                        M = cn.M(4.0f);
                    }
                    rect.left = M;
                    if (b7 != 3) {
                        i = cn.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cn.M(4.0f);
                rect.right = cn.M(4.0f);
                return;
            case 12:
                eo9 eo9Var2 = (eo9) recyclerView.W(view);
                if (eo9Var2 != null) {
                    int b8 = eo9Var2.b() % 4;
                    if (b8 == 0) {
                        M2 = 0;
                    } else {
                        M2 = cn.M(4.0f);
                    }
                    rect.left = M2;
                    if (b8 != 3) {
                        i = cn.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cn.M(4.0f);
                rect.right = cn.M(4.0f);
                return;
            case 13:
                eo9 eo9Var3 = (eo9) recyclerView.W(view);
                if (eo9Var3 != null) {
                    if (eo9Var3.f != 5) {
                        rect.right = 0;
                        rect.left = 0;
                        return;
                    }
                    int b9 = eo9Var3.b() % 4;
                    if (b9 == 0) {
                        M3 = 0;
                    } else {
                        M3 = cn.M(4.0f);
                    }
                    rect.left = M3;
                    if (b9 != 3) {
                        i = cn.M(4.0f);
                    }
                    rect.right = i;
                    return;
                }
                rect.left = cn.M(4.0f);
                rect.right = cn.M(4.0f);
                return;
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                return;
            case 15:
                int U2 = RecyclerView.U(view);
                rect.left = cn.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == sp9Var.b() - 1) {
                    rect.right = cn.M(12.0f);
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, sp9Var);
                rect.top = 1;
                return;
        }
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        View view;
        Canvas canvas2;
        float M;
        int i;
        switch (this.a) {
            case 16:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i2 = childCount - 1;
                int i3 = 0;
                while (i3 < i2) {
                    View childAt = recyclerView.getChildAt(i3);
                    if (i3 < childCount - 2) {
                        view = recyclerView.getChildAt(i3 + 1);
                    } else {
                        view = null;
                    }
                    if (RecyclerView.U(childAt) >= 0 && !(childAt instanceof vh5) && !(view instanceof vh5)) {
                        int bottom = childAt.getBottom();
                        if (xo6.a0) {
                            M = 0.0f;
                        } else {
                            M = cn.M(72.0f);
                        }
                        float f = M;
                        float f2 = bottom;
                        if (xo6.a0) {
                            i = cn.M(72.0f);
                        } else {
                            i = 0;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f, f2, width - i, f2, l8c.h0);
                    } else {
                        canvas2 = canvas;
                    }
                    i3++;
                    canvas = canvas2;
                }
                return;
            default:
                return;
        }
    }
}
