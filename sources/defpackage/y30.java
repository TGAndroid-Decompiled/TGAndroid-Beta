package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class y30 extends a {
    public final byte L1;
    public final Object M1;

    public y30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((zm3) this.M1).h.a(false, true);
                return;
            default:
                super.C();
                return;
        }
    }

    @Override
    public final boolean F() {
        switch (this.L1) {
            case 1:
                tl3 tl3Var = ((zm3) this.M1).K3;
                if (tl3Var != null && tl3Var.c()) {
                    return true;
                }
                return false;
            default:
                return super.F();
        }
    }

    @Override
    public final void H(boolean z) {
        float f;
        switch (this.L1) {
            case 1:
                tl3 tl3Var = ((zm3) this.M1).K3;
                if (tl3Var != null && tl3Var.c() && getBackButton() != null) {
                    ViewPropertyAnimator animate = getBackButton().animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                }
                super.H(z);
                return;
            default:
                super.H(z);
                return;
        }
    }

    @Override
    public final void J(String str) {
        switch (this.L1) {
            case 1:
                ((zm3) this.M1).c0.b(true);
                setSearchFieldText("");
                return;
            default:
                super.J(str);
                return;
        }
    }

    @Override
    public final void M(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.M(i, z);
                if (!z) {
                    profileActivity.T5 = i;
                    profileActivity.t4();
                    ImageView imageView2 = profileActivity.b1;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.M0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    return;
                }
                return;
            default:
                super.M(i, z);
                return;
        }
    }

    @Override
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                if (!super.V(view) && view != ((zm3) this.M1).q0) {
                    return false;
                }
                return true;
            default:
                return super.V(view);
        }
    }

    @Override
    public final void W(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.W(viewArr, zArr);
                ((zm3) this.M1).h.a(true, true);
                return;
            default:
                super.W(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                mm3 mm3Var = zm3Var.b0;
                if (mm3Var != null && mm3Var.getAlpha() > 0.0f && zm3Var.b.f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.L1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.M1).F4(false);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                sx5 sx5Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                sx5Var.getHitRect(rect);
                if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((j40) obj).b.invalidate();
                return;
            case 1:
            case 6:
            default:
                super.setAlpha(f);
                return;
            case 2:
                super.setAlpha(f);
                ((zf8) obj).b.invalidate();
                return;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                return;
            case 4:
                super.setAlpha(f);
                ((ir8) obj).b.invalidate();
                return;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((lt8) obj).b.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                secretMediaViewer.r.setAlpha(f);
                secretMediaViewer.n.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setSearchFieldText(String str) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                zm3Var.b0.r.setText(str);
                l7 l7Var = zm3Var.b0.r;
                l7Var.setSelection(l7Var.length());
                return;
            default:
                super.setSearchFieldText(str);
                return;
        }
    }

    @Override
    public final void setTag(Object obj) {
        boolean z;
        switch (this.L1) {
            case 5:
                super.setTag(obj);
                lt8 lt8Var = (lt8) this.M1;
                y30 y30Var = lt8Var.G1;
                if (y30Var != null && y30Var.getTag() != null) {
                    if (ro2.h(aje.u0(aje.b5, lt8Var.K0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nm.q3(lt8Var, z);
                    return;
                }
                e eVar = lt8Var.k1;
                if (eVar != null) {
                    nm.q3(lt8Var, eVar.isLightStatusBar());
                    return;
                }
                return;
            default:
                super.setTag(obj);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        View view;
        switch (this.L1) {
            case 1:
                if (f != getTranslationY() && (view = ((zm3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void t(boolean z) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                zm3Var.b0.r.getText().clear();
                if (z && zm3Var.b0.r.isFocused()) {
                    nm.x1(zm3Var.b0.r);
                }
                zm3Var.b0.r.clearFocus();
                zm3Var.c0.b(false);
                return;
            default:
                super.t(z);
                return;
        }
    }

    public y30(uv7 uv7Var, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.L1 = b;
        this.M1 = uv7Var;
    }
}
