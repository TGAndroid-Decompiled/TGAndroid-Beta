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
public final class wi4 extends oa {
    public final Context d;
    public final zi4 e;

    public wi4(zi4 zi4Var, Context context) {
        this.e = zi4Var;
        this.d = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 0 && i != 2 && i != 5 && i != 9 && i != 11) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.Q.size();
    }

    @Override
    public final int d(int i) {
        qi4 qi4Var = (qi4) this.e.Q.get(i);
        if (qi4Var == null) {
            return 3;
        }
        return qi4Var.a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        zi4 zi4Var = this.e;
        ArrayList arrayList = zi4Var.Q;
        qi4 qi4Var = (qi4) arrayList.get(i);
        if (qi4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((qi4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = ig9Var.f;
            View view = ig9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((wtb) view).setText(qi4Var.d);
                                return;
                            case 7:
                                ((ti4) view).e(qi4Var.m, z);
                                return;
                            case 8:
                                hi4 hi4Var = (hi4) view;
                                if (hi4Var.c != z) {
                                    hi4Var.c = z;
                                    hi4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                oi4 oi4Var = (oi4) view;
                                zi4Var.J = oi4Var;
                                oi4Var.e(bn.cloneSpans(zi4Var.x, -1, oi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                oi4 oi4Var2 = zi4Var.J;
                                if (zi4Var.getUserConfig().p()) {
                                    i7 = zi4Var.F;
                                }
                                oi4Var2.d(i7, false);
                                zi4Var.J.setText(kh6.M0(2131750575, null));
                                return;
                            case 10:
                                xb8 xb8Var = (xb8) view;
                                xb8Var.setCloseAsLock(!zi4Var.getUserConfig().p());
                                if (zi4Var.getUserConfig().p()) {
                                    i7 = zi4Var.F;
                                }
                                xb8Var.a(i7, false);
                                xb8Var.setOnColorClick(new xx1(this, xb8Var, (byte) 22));
                                return;
                            case 11:
                                pi4 pi4Var = (pi4) view;
                                zi4Var.K = pi4Var;
                                pi4Var.setText(qi4Var.d);
                                mj mjVar = pi4Var.r;
                                mjVar.setText(qi4Var.e);
                                mjVar.setOnClickListener(qi4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    fi4 fi4Var = (fi4) view;
                    boolean z3 = qi4Var.l;
                    ImageView imageView = fi4Var.a;
                    TextView textView = fi4Var.b;
                    if (z3) {
                        i2 = nwb.q7;
                    } else {
                        i2 = nwb.o6;
                    }
                    lxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = nwb.p7;
                    } else {
                        i3 = nwb.q6;
                    }
                    lxb.X(textView, i3, null);
                    int i8 = qi4Var.k;
                    String str = qi4Var.d;
                    ImageView imageView2 = fi4Var.a;
                    if (!kh6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (kh6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = bm.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = fi4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        fi4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (fi4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = bm.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(t63.h).start();
                        } else {
                            if (z2) {
                                f2 = bm.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    fi4Var.d = z;
                    fi4Var.setWillNotDraw(!z);
                    fi4Var.c = i8;
                    return;
                }
                kjc kjcVar = (kjc) view;
                String str2 = qi4Var.i;
                if (str2 != null) {
                    kjcVar.d(str2, qi4Var.d, null, z);
                    return;
                }
                long j = qi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = zi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = kh6.M0(2131753142, null);
                        } else if (X1.contact) {
                            M02 = kh6.M0(2131750750, null);
                        } else {
                            M02 = kh6.M0(2131750677, null);
                        }
                        kjcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = zi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (we2.Y(M03)) {
                        M0 = kh6.M0(2131751948, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = we2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = kh6.H(',', "Subscribers", i9);
                        } else {
                            M0 = kh6.H(',', "Members", i9);
                        }
                    } else if (!we2.t0(M03)) {
                        if (we2.T(M03) && !M03.megagroup) {
                            M0 = kh6.M0(2131752292, null);
                        } else {
                            M0 = kh6.M0(2131748376, null);
                        }
                    } else if (we2.T(M03) && !M03.megagroup) {
                        M0 = kh6.M0(2131752281, null);
                    } else {
                        M0 = kh6.M0(2131748373, null);
                    }
                    kjcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            zk5 zk5Var = (zk5) view;
            boolean z4 = qi4Var.f;
            String str3 = qi4Var.d;
            if (z4) {
                zk5Var.setText(zi4.E0(0, str3, false));
            } else {
                zk5Var.setText(str3);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        int i2;
        kjc kjcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        iwb iwbVar2;
        iwb iwbVar3;
        Context context = this.d;
        zi4 zi4Var = this.e;
        switch (i) {
            case 0:
                view = new zk5(context, 22);
                kjcVar = view;
                break;
            case 1:
                kjc kjcVar2 = new kjc(context, 6, 0, false);
                kjcVar2.setSelfAsSavedMessages(true);
                kjcVar = kjcVar2;
                break;
            case 2:
                String M0 = kh6.M0(2131750690, null);
                iwbVar = ((e) zi4Var).resourceProvider;
                ?? aw3Var = new aw3(this.d, (hva) zi4Var.fragmentView, M0, false, 12, iwbVar);
                zi4Var.L = aw3Var;
                aw3Var.r = false;
                aw3Var.s = true;
                xv3 xv3Var = aw3Var.b;
                xv3Var.getEditText().setEmojiColor(Integer.valueOf(zi4Var.getThemedColor(nwb.Di)));
                xv3Var.setEmojiViewCacheType(25);
                xv3Var.setText(zi4Var.x);
                i2 = ((e) zi4Var).currentAccount;
                qm.r(i2, zi4Var.y);
                jw3 editText = xv3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                xv3Var.getEditText().setImeOptions(268435462);
                kjcVar = aw3Var;
                break;
            case 3:
                kjcVar = new ska(context, (op9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (kh6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, k1f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (kh6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (kh6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = kh6.a0;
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
                frameLayout.addView(textView, k1f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                kjcVar = frameLayout;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                kdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                kdVar.addView((View) imageView2, k1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kh3(kdVar, (byte) 14));
                view = kdVar;
                kjcVar = view;
                break;
            case 6:
            default:
                kjcVar = new wtb(context);
                break;
            case 7:
                i5 = ((e) zi4Var).currentAccount;
                kjcVar = new vi4(this, this.d, zi4Var, i5, zi4Var.r.a);
                break;
            case 8:
                kjcVar = new hi4(context);
                break;
            case 9:
                kjcVar = new oi4(zi4Var, context);
                break;
            case 10:
                Activity parentActivity = zi4Var.getParentActivity();
                i6 = ((e) zi4Var).currentAccount;
                iwbVar2 = ((e) zi4Var).resourceProvider;
                kjcVar = new xb8(2, i6, iwbVar2, parentActivity);
                break;
            case 11:
                iwbVar3 = ((e) zi4Var).resourceProvider;
                kjcVar = new pi4(context, iwbVar3);
                break;
        }
        return new ig9(kjcVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 2 && i == 9) {
            zi4 zi4Var = this.e;
            ((oi4) ig9Var.a).e(bn.cloneSpans(zi4Var.x, -1, zi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            aw3 aw3Var = (aw3) ig9Var.a;
            aw3Var.b.m(true);
            aw3Var.b.l();
        }
    }
}
