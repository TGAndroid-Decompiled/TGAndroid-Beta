package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ym4 extends oa {
    public final Context d;
    public final bn4 e;

    public ym4(bn4 bn4Var, Context context) {
        this.e = bn4Var;
        this.d = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 0 && i != 2 && i != 5 && i != 9 && i != 11) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.T.size();
    }

    @Override
    public final int d(int i) {
        tm4 tm4Var = (tm4) this.e.T.get(i);
        if (tm4Var == null) {
            return 3;
        }
        return tm4Var.a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        bn4 bn4Var = this.e;
        ArrayList arrayList = bn4Var.T;
        tm4 tm4Var = (tm4) arrayList.get(i);
        if (tm4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((tm4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = co9Var.f;
            View view = co9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((r3c) view).setText(tm4Var.d);
                                return;
                            case 7:
                                ((vm4) view).e(tm4Var.m, z);
                                return;
                            case 8:
                                lm4 lm4Var = (lm4) view;
                                if (lm4Var.c != z) {
                                    lm4Var.c = z;
                                    lm4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                rm4 rm4Var = (rm4) view;
                                bn4Var.M = rm4Var;
                                rm4Var.e(cn.cloneSpans(bn4Var.x, -1, rm4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                rm4 rm4Var2 = bn4Var.M;
                                if (bn4Var.getUserConfig().p()) {
                                    i7 = bn4Var.I;
                                }
                                rm4Var2.d(i7, false);
                                bn4Var.M.setText(on6.M0(2131750576, null));
                                return;
                            case 10:
                                mj8 mj8Var = (mj8) view;
                                mj8Var.setCloseAsLock(!bn4Var.getUserConfig().p());
                                if (bn4Var.getUserConfig().p()) {
                                    i7 = bn4Var.I;
                                }
                                mj8Var.a(i7, false);
                                mj8Var.setOnColorClick(new py1(this, mj8Var, (byte) 22));
                                return;
                            case 11:
                                sm4 sm4Var = (sm4) view;
                                bn4Var.N = sm4Var;
                                sm4Var.setText(tm4Var.d);
                                nj njVar = sm4Var.r;
                                njVar.setText(tm4Var.e);
                                njVar.setOnClickListener(tm4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    jm4 jm4Var = (jm4) view;
                    boolean z3 = tm4Var.l;
                    ImageView imageView = jm4Var.a;
                    TextView textView = jm4Var.b;
                    if (z3) {
                        i2 = j6c.k7;
                    } else {
                        i2 = j6c.i6;
                    }
                    m7c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = j6c.j7;
                    } else {
                        i3 = j6c.k6;
                    }
                    m7c.X(textView, i3, null);
                    int i8 = tm4Var.k;
                    String str = tm4Var.d;
                    ImageView imageView2 = jm4Var.a;
                    if (!on6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (on6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = cm.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = cm.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = jm4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        jm4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (jm4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = cm.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(i83.h).start();
                        } else {
                            if (z2) {
                                f2 = cm.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    jm4Var.d = z;
                    jm4Var.setWillNotDraw(!z);
                    jm4Var.c = i8;
                    return;
                }
                wtc wtcVar = (wtc) view;
                String str2 = tm4Var.i;
                if (str2 != null) {
                    wtcVar.d(str2, tm4Var.d, null, z);
                    return;
                }
                long j = tm4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = bn4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = on6.M0(2131753143, null);
                        } else if (X1.contact) {
                            M02 = on6.M0(2131750751, null);
                        } else {
                            M02 = on6.M0(2131750678, null);
                        }
                        wtcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = bn4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (dg2.Y(M03)) {
                        M0 = on6.M0(2131751949, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = dg2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = on6.H(',', "Subscribers", i9);
                        } else {
                            M0 = on6.H(',', "Members", i9);
                        }
                    } else if (!dg2.t0(M03)) {
                        if (dg2.T(M03) && !M03.megagroup) {
                            M0 = on6.M0(2131752293, null);
                        } else {
                            M0 = on6.M0(2131748323, null);
                        }
                    } else if (dg2.T(M03) && !M03.megagroup) {
                        M0 = on6.M0(2131752282, null);
                    } else {
                        M0 = on6.M0(2131748320, null);
                    }
                    wtcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            qq5 qq5Var = (qq5) view;
            boolean z4 = tm4Var.f;
            String str3 = tm4Var.d;
            if (z4) {
                qq5Var.setText(bn4.M0(0, str3, false));
            } else {
                qq5Var.setText(str3);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        int i2;
        wtc wtcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        f6c f6cVar2;
        f6c f6cVar3;
        Context context = this.d;
        bn4 bn4Var = this.e;
        switch (i) {
            case 0:
                view = new qq5(context, 22);
                wtcVar = view;
                break;
            case 1:
                wtc wtcVar2 = new wtc(context, 6, 0, false);
                wtcVar2.setSelfAsSavedMessages(true);
                wtcVar = wtcVar2;
                break;
            case 2:
                String M0 = on6.M0(2131750691, null);
                f6cVar = ((e) bn4Var).resourceProvider;
                ?? cz3Var = new cz3(this.d, (l4b) bn4Var.fragmentView, M0, false, 12, f6cVar);
                bn4Var.O = cz3Var;
                cz3Var.r = false;
                cz3Var.s = true;
                zy3 zy3Var = cz3Var.b;
                zy3Var.getEditText().setEmojiColor(Integer.valueOf(bn4Var.getThemedColor(j6c.xi)));
                zy3Var.setEmojiViewCacheType(25);
                zy3Var.setText(bn4Var.x);
                i2 = ((e) bn4Var).currentAccount;
                rm.r(i2, bn4Var.y);
                lz3 editText = zy3Var.getEditText();
                editText.addTextChangedListener(new bj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(cm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                zy3Var.getEditText().setImeOptions(268435462);
                wtcVar = cz3Var;
                break;
            case 3:
                wtcVar = new aua(context, (le9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (on6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, zdf.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (on6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (on6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = on6.a0;
                if (z) {
                    f = 0.0f;
                } else {
                    f = 72.0f;
                }
                if (z) {
                    f2 = 72.0f;
                } else {
                    f2 = 0.0f;
                }
                frameLayout.addView(textView, zdf.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                wtcVar = frameLayout;
                break;
            case 5:
                ld ldVar = new ld(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                ldVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ldVar.addView((View) imageView2, zdf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kk3(ldVar, (byte) 14));
                view = ldVar;
                wtcVar = view;
                break;
            case 6:
            default:
                wtcVar = new r3c(context);
                break;
            case 7:
                i5 = ((e) bn4Var).currentAccount;
                wtcVar = new xm4(this, this.d, bn4Var, i5, bn4Var.r.a);
                break;
            case 8:
                wtcVar = new lm4(context);
                break;
            case 9:
                wtcVar = new rm4(bn4Var, context);
                break;
            case 10:
                Activity parentActivity = bn4Var.getParentActivity();
                i6 = ((e) bn4Var).currentAccount;
                f6cVar2 = ((e) bn4Var).resourceProvider;
                wtcVar = new mj8(2, i6, f6cVar2, parentActivity);
                break;
            case 11:
                f6cVar3 = ((e) bn4Var).resourceProvider;
                wtcVar = new sm4(context, f6cVar3);
                break;
        }
        return new co9(wtcVar);
    }

    @Override
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        if (i != 2 && i == 9) {
            bn4 bn4Var = this.e;
            ((rm4) co9Var.a).e(cn.cloneSpans(bn4Var.x, -1, bn4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(co9 co9Var) {
        if (co9Var.f == 2) {
            cz3 cz3Var = (cz3) co9Var.a;
            cz3Var.b.m(true);
            cz3Var.b.l();
        }
    }
}
