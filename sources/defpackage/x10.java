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
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class x10 extends a {
    public final byte H1;
    public final Object I1;

    public x10(byte b, Context context, Object obj) {
        super(context, null);
        this.H1 = b;
        this.I1 = obj;
    }

    @Override
    public final boolean B() {
        switch (this.H1) {
            case 2:
                ui3 ui3Var = ((dk3) this.I1).H3;
                if (ui3Var != null && ui3Var.c()) {
                    return true;
                }
                return false;
            default:
                return super.B();
        }
    }

    @Override
    public final void C(boolean z) {
        float f;
        switch (this.H1) {
            case 2:
                ui3 ui3Var = ((dk3) this.I1).H3;
                if (ui3Var != null && ui3Var.c() && getBackButton() != null) {
                    ViewPropertyAnimator animate = getBackButton().animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                }
                super.C(z);
                return;
            default:
                super.C(z);
                return;
        }
    }

    @Override
    public final void H(int i, boolean z) {
        ImageView imageView;
        switch (this.H1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.I1;
                super.H(i, z);
                if (!z) {
                    profileActivity.I5 = i;
                    profileActivity.V3();
                    ImageView imageView2 = profileActivity.Y0;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.J0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    return;
                }
                return;
            default:
                super.H(i, z);
                return;
        }
    }

    @Override
    public final boolean Q(View view) {
        switch (this.H1) {
            case 2:
                if (!super.Q(view) && view != ((dk3) this.I1).n0) {
                    return false;
                }
                return true;
            default:
                return super.Q(view);
        }
    }

    @Override
    public final void R(View[] viewArr, boolean[] zArr) {
        switch (this.H1) {
            case 2:
                super.R(viewArr, zArr);
                ((dk3) this.I1).h.a(true, true);
                return;
            default:
                super.R(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.H1) {
            case 2:
                dk3 dk3Var = (dk3) this.I1;
                qj3 qj3Var = dk3Var.Y;
                if (qj3Var != null && qj3Var.getAlpha() > 0.0f && dk3Var.b.f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void o(boolean z) {
        switch (this.H1) {
            case 2:
                dk3 dk3Var = (dk3) this.I1;
                dk3Var.Y.r.getText().clear();
                if (z && dk3Var.Y.r.isFocused()) {
                    gl.u1(dk3Var.Y.r);
                }
                dk3Var.Y.r.clearFocus();
                dk3Var.Z.b(false);
                return;
            default:
                super.o(z);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.H1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.I1).h4(false);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.I1;
                f36 f36Var = profileActivity.Y;
                Rect rect = profileActivity.M2;
                f36Var.getHitRect(rect);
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
        int i;
        byte b = this.H1;
        Object obj = this.I1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((i20) obj).b.invalidate();
                return;
            case 1:
                s12 s12Var = (s12) obj;
                p02 p02Var = s12Var.A2;
                TextView textView = s12Var.g3;
                p02 p02Var2 = s12Var.u3;
                float alpha = getAlpha();
                super.setAlpha(f);
                if (alpha != f) {
                    float f2 = 0.0f;
                    if (textView != null) {
                        float f3 = 1.0f - f;
                        textView.setAlpha(f3);
                        if (f3 > 0.0f) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        textView.setVisibility(i);
                    }
                    s12Var.M0();
                    s12Var.b.invalidate();
                    if (p02Var != null && p02Var2 != null) {
                        Object tag = p02Var.getTag();
                        k12 k12Var = s12Var.v2;
                        if (tag == null) {
                            if (k12Var == null || k12Var.M()) {
                                p02Var2.setAlpha(1.0f - f);
                                p02Var2.setTranslationY(gl.M(44.0f) * f);
                            }
                            p02Var.setTranslationY(gl.M(48.0f) * f);
                            return;
                        } else if (k12Var == null) {
                            if (f == 0.0f) {
                                f2 = 1.0f;
                            }
                            if (p02Var2.getAlpha() != f2) {
                                p02Var2.setAlpha(f2);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
            case 6:
            default:
                super.setAlpha(f);
                return;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).f0.invalidate();
                return;
            case 4:
                super.setAlpha(f);
                ((wk8) obj).b.invalidate();
                return;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((an8) obj).b.invalidate();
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
    public final void setTag(Object obj) {
        boolean z;
        switch (this.H1) {
            case 5:
                super.setTag(obj);
                an8 an8Var = (an8) this.I1;
                x10 x10Var = an8Var.H1;
                if (x10Var != null && x10Var.getTag() != null) {
                    if (en2.h(pqb.v0(pqb.h5, an8Var.J0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gl.m3(an8Var, z);
                    return;
                }
                e eVar = an8Var.l1;
                if (eVar != null) {
                    gl.m3(an8Var, eVar.isLightStatusBar());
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
        switch (this.H1) {
            case 2:
                if (f != getTranslationY() && (view = ((dk3) this.I1).fragmentView) != null) {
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
    public final void setVisibility(int i) {
        switch (this.H1) {
            case 1:
                super.setVisibility(i);
                ((s12) this.I1).M0();
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    @Override
    public final void y() {
        switch (this.H1) {
            case 2:
                super.y();
                ((dk3) this.I1).h.a(false, true);
                return;
            default:
                super.y();
                return;
        }
    }

    public x10(ap7 ap7Var, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.H1 = b;
        this.I1 = ap7Var;
    }
}
