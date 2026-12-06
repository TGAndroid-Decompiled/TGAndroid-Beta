package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class za7 extends FrameLayout {
    public final byte a;
    public final kb7 b;

    public za7(kb7 kb7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kb7Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        kb7 kb7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ab7 ab7Var = kb7Var.a0;
                ab7Var.e(canvas);
                ArrayList arrayList = ab7Var.G;
                boolean z = true;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    by3 by3Var = (by3) f10.g(1, arrayList);
                    ImageReceiver imageReceiver = by3Var.r;
                    sr5 sr5Var = imageReceiver.g0;
                    if (sr5Var == null) {
                        sr5Var = imageReceiver.P;
                    }
                    if (sr5Var == null) {
                        sr5Var = imageReceiver.X;
                    }
                    if (sr5Var != null) {
                        String str = by3Var.s;
                        if (str == null) {
                            TLRPC.Document document = sr5Var.i;
                            if (document != null) {
                                str = df4.s("tgs", document);
                                by3Var.s = str;
                            } else {
                                str = df4.s("tgs", sr5Var.f);
                                by3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = rr5.z().s(by3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    kb7Var.X.h((f < 0.0f || f >= 1.0f) ? false : false);
                }
                if (!ab7Var.G.isEmpty()) {
                    invalidate();
                    return;
                }
                return;
            default:
                if (kb7Var.E > 0.0f && kb7Var.h != null) {
                    kb7Var.n.reset();
                    float width = getWidth() / kb7Var.e.getWidth();
                    kb7Var.n.postScale(width, width);
                    kb7Var.f.setLocalMatrix(kb7Var.n);
                    kb7Var.h.setAlpha((int) (kb7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), kb7Var.h);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas2);
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    this.b.onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        int measuredHeight;
        bb7 bb7Var;
        int height;
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                kb7 kb7Var = this.b;
                if (!kb7Var.g0 || kb7Var.h0) {
                    ArrayList arrayList = kb7Var.N;
                    gb7 gb7Var = kb7Var.K;
                    if (kb7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        kb7Var.b(iArr);
                        kb7Var.X.setScaleX(kb7Var.W.getScaleX());
                        kb7Var.X.setScaleY(kb7Var.W.getScaleY());
                        int[] iArr2 = kb7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight2 = gb7Var.getMeasuredHeight() - kb7Var.X.getHeight();
                        if (kb7Var.e0 != null) {
                            i5 = ul.M(320.0f);
                        } else {
                            i5 = 0;
                        }
                        int i6 = measuredHeight2 + i5;
                        int M = ul.M(8.0f) + kb7Var.d.b;
                        if (arrayList.isEmpty()) {
                            f = -6.0f;
                        } else {
                            f = 48.0f;
                        }
                        int M2 = ul.M(f);
                        ViewGroup viewGroup = kb7Var.Z;
                        if (viewGroup == null) {
                            measuredHeight = 0;
                        } else {
                            measuredHeight = viewGroup.getMeasuredHeight();
                        }
                        int i7 = M2 + measuredHeight;
                        int measuredHeight3 = (kb7Var.G.getMeasuredHeight() - ul.M(8.0f)) - kb7Var.d.d;
                        if (iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - i7;
                        }
                        if (iArr[1] - i6 < M) {
                            iArr[1] = M + i6;
                        }
                        if (kb7Var.W.getHeight() + iArr[1] + i7 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - i7) - kb7Var.W.getHeight();
                        }
                        kb7Var.X.setX(ul.M(6.0f) + (iArr[0] - (bb7Var.getWidth() - kb7Var.X.l())));
                        kb7Var.X.setY(iArr[1]);
                        if (kb7Var.p0) {
                            iArr[0] = iArr[0] - (kb7Var.Y - kb7Var.W.l());
                        }
                        gb7Var.setX((ul.M(7.0f) + iArr[0]) - gb7Var.getMeasuredWidth());
                        if (kb7Var.g0) {
                            er8.t(gb7Var.animate().translationY(((kb7Var.X.getHeight() + iArr[1]) - gb7Var.getMeasuredHeight()) - gb7Var.getTop()), uc2.V, 250L);
                        } else {
                            gb7Var.setY((kb7Var.X.getHeight() + iArr[1]) - gb7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = kb7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((ul.M(7.0f) + iArr[0]) - kb7Var.Z.getMeasuredWidth());
                            ViewGroup viewGroup3 = kb7Var.Z;
                            int i8 = iArr[1];
                            if (arrayList.isEmpty()) {
                                height = -ul.M(6.0f);
                            } else {
                                height = kb7Var.X.getHeight();
                            }
                            viewGroup3.setY(i8 + height);
                        }
                        FrameLayout frameLayout = kb7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(f10.d(6.0f, (kb7Var.X.l() + iArr[0]) - kb7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = kb7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = kb7Var.d0;
                                float max = Math.max(kb7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                kb7Var.c0 = max;
                                frameLayout2.setY(max);
                                cb7 cb7Var = kb7Var.e0;
                                if (cb7Var != null) {
                                    cb7Var.setY(Math.max(kb7Var.d.b, (kb7Var.l0.top - ul.M(24.0f)) - kb7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height2 = (kb7Var.X.getHeight() + iArr[1]) - gb7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = kb7Var.d0;
                                float max2 = Math.max(kb7Var.d.b, height2 - frameLayout3.getMeasuredHeight()) + ul.M(24.0f);
                                kb7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                cb7 cb7Var2 = kb7Var.e0;
                                if (cb7Var2 != null) {
                                    cb7Var2.setY(Math.max(0.0f, (height2 - cb7Var2.getMeasuredHeight()) - kb7Var.c0));
                                }
                            }
                        }
                    }
                    kb7Var.g0 = true;
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                kb7 kb7Var = this.b;
                yl0.d(kb7Var.j0, kb7Var.F);
                ViewGroup viewGroup = kb7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
