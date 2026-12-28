package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class y91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final aa1 b;

    public y91(aa1 aa1Var, Context context) {
        this.b = aa1Var;
        this.a = context;
    }

    public final ba1 a(float f, float f2) {
        ba1 ba1Var;
        aa1 aa1Var = this.b;
        if (aa1Var.n != null) {
            int i = aa1Var.e;
            float measuredWidth = aa1Var.getMeasuredWidth() / 7.0f;
            float M = nm.M(52.0f);
            int M2 = nm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < aa1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + nm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (ba1Var = (ba1) aa1Var.n.get(i3, null)) != null) {
                    return ba1Var;
                }
                i++;
                if (i >= 7) {
                    i2++;
                    i = 0;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        final ba1 a;
        jr5 jr5Var;
        super.onLongPress(motionEvent);
        aa1 aa1Var = this.b;
        da1 da1Var = aa1Var.y;
        if (da1Var.i0 == 0 && !nm.S1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                aa1Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = da1Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            yv1 yv1Var = new yv1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, da1Var.getResourceProvider(), da1Var.getParentActivity());
            cke.h(aje.A8, da1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            a8 a8Var = new a8(da1Var.getParentActivity(), true, false);
            a8Var.k(ki6.M0(2131748707, null), 2131232239, null);
            a8Var.setMinimumWidth(160);
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final y91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jr5 jr5Var2;
                    jr5 jr5Var3;
                    jr5 jr5Var4;
                    jr5 jr5Var5;
                    byte b = r3;
                    ba1 ba1Var = a;
                    y91 y91Var = this.b;
                    switch (b) {
                        case 0:
                            da1 da1Var2 = y91Var.b.y;
                            jr5Var2 = ((e) da1Var2).parentLayout;
                            if (jr5Var2 != null) {
                                jr5Var3 = ((e) da1Var2).parentLayout;
                                if (jr5Var3.getFragmentStack().size() >= 3) {
                                    jr5Var4 = ((e) da1Var2).parentLayout;
                                    List fragmentStack = jr5Var4.getFragmentStack();
                                    jr5Var5 = ((e) da1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(jr5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof yv1) {
                                        nm.i3(new fx0(y91Var, (yv1) eVar, ba1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            da1Var2.finishPreviewFragment();
                            return;
                        default:
                            da1 da1Var3 = y91Var.b.y;
                            int i = ba1Var.h;
                            da1Var3.U = i;
                            da1Var3.T = i;
                            da1Var3.K = true;
                            da1Var3.K0();
                            da1Var3.B0();
                            da1Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
            if (da1Var.h0) {
                a8 a8Var2 = new a8(da1Var.getParentActivity(), false, false);
                a8Var2.k(ki6.M0(2131745206, null), 2131232372, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final y91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        jr5 jr5Var2;
                        jr5 jr5Var3;
                        jr5 jr5Var4;
                        jr5 jr5Var5;
                        byte b = r3;
                        ba1 ba1Var = a;
                        y91 y91Var = this.b;
                        switch (b) {
                            case 0:
                                da1 da1Var2 = y91Var.b.y;
                                jr5Var2 = ((e) da1Var2).parentLayout;
                                if (jr5Var2 != null) {
                                    jr5Var3 = ((e) da1Var2).parentLayout;
                                    if (jr5Var3.getFragmentStack().size() >= 3) {
                                        jr5Var4 = ((e) da1Var2).parentLayout;
                                        List fragmentStack = jr5Var4.getFragmentStack();
                                        jr5Var5 = ((e) da1Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(jr5Var5.getFragmentStack().size() - 3);
                                        if (eVar instanceof yv1) {
                                            nm.i3(new fx0(y91Var, (yv1) eVar, ba1Var, (byte) 11), 300L);
                                        }
                                    }
                                }
                                da1Var2.finishPreviewFragment();
                                return;
                            default:
                                da1 da1Var3 = y91Var.b.y;
                                int i = ba1Var.h;
                                da1Var3.U = i;
                                da1Var3.T = i;
                                da1Var3.K = true;
                                da1Var3.K0();
                                da1Var3.B0();
                                da1Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                a8 a8Var3 = new a8(da1Var.getParentActivity(), false, true);
                a8Var3.k(ki6.M0(2131752012, null), 2131232123, null);
                a8Var3.setMinimumWidth(160);
                a8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final y91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        jr5 jr5Var2;
                        jr5 jr5Var3;
                        jr5 jr5Var4;
                        byte b = r2;
                        y91 y91Var = this.b;
                        switch (b) {
                            case 0:
                                da1 da1Var2 = y91Var.b.y;
                                jr5Var2 = ((e) da1Var2).parentLayout;
                                if (jr5Var2.getFragmentStack().size() >= 3) {
                                    jr5Var3 = ((e) da1Var2).parentLayout;
                                    List fragmentStack = jr5Var3.getFragmentStack();
                                    jr5Var4 = ((e) da1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(jr5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof yv1) {
                                        qk.q(da1Var2, 1, da1Var2.getMessagesController().b2(Long.valueOf(da1Var2.y)), null, false, new fj2(y91Var, (yv1) eVar, false, (byte) 13), null);
                                    }
                                }
                                da1Var2.finishPreviewFragment();
                                return;
                            default:
                                y91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            da1Var.w = new ub((byte) 4, this.a, this);
            da1Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final y91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jr5 jr5Var2;
                    jr5 jr5Var3;
                    jr5 jr5Var4;
                    byte b = r2;
                    y91 y91Var = this.b;
                    switch (b) {
                        case 0:
                            da1 da1Var2 = y91Var.b.y;
                            jr5Var2 = ((e) da1Var2).parentLayout;
                            if (jr5Var2.getFragmentStack().size() >= 3) {
                                jr5Var3 = ((e) da1Var2).parentLayout;
                                List fragmentStack = jr5Var3.getFragmentStack();
                                jr5Var4 = ((e) da1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(jr5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof yv1) {
                                    qk.q(da1Var2, 1, da1Var2.getMessagesController().b2(Long.valueOf(da1Var2.y)), null, false, new fj2(y91Var, (yv1) eVar, false, (byte) 13), null);
                                }
                            }
                            da1Var2.finishPreviewFragment();
                            return;
                        default:
                            y91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            da1Var.w.setVisibility(8);
            da1Var.w.setFitsSystemWindows(true);
            jr5Var = ((e) da1Var).parentLayout;
            jr5Var.getOverlayContainerView().addView(da1Var.w, nqh.c(-1.0f, -1));
            da1Var.G0();
            da1Var.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jr5 jr5Var;
        jr5 jr5Var2;
        jr5 jr5Var3;
        jr5 jr5Var4;
        jr5 jr5Var5;
        ba1 a;
        xa7 xa7Var;
        ph8 ph8Var;
        aa1 aa1Var = this.b;
        da1 da1Var = aa1Var.y;
        jr5Var = ((e) da1Var).parentLayout;
        if (jr5Var != null) {
            if (((da1Var.i0 == 1 && aa1Var.n != null) || da1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (xa7Var = a.a) != null && (ph8Var = da1Var.Q) != null) {
                if (da1Var.j0 != null) {
                    qkb orCreateStoryViewer = da1Var.getOrCreateStoryViewer();
                    Context context = aa1Var.getContext();
                    xa7 xa7Var2 = a.a;
                    TL_stories.StoryItem storyItem = xa7Var2.l;
                    int j1 = xa7Var2.j1();
                    wdb wdbVar = da1Var.j0;
                    i75 i75Var = da1Var.k0;
                    orCreateStoryViewer.h = b6f.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(wdbVar.d));
                    orCreateStoryViewer.S0 = j1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, wdbVar, null, i75Var, true);
                } else {
                    int j12 = xa7Var.j1();
                    int i = a.c;
                    uqa uqaVar = (uqa) ph8Var.b;
                    kqa[] kqaVarArr = uqaVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < kqaVarArr[0].a.size(); i3++) {
                        if (((xa7) kqaVarArr[0].a.get(i3)).j1() == j12) {
                            i2 = i3;
                        }
                    }
                    spa R = uqaVar.R(0);
                    if (i2 >= 0 && R != null) {
                        uqaVar.w();
                        R.s.g1(i2, 0);
                    } else {
                        uqaVar.C0(0, j12, i, true);
                    }
                    if (R != null) {
                        R.K = j12;
                        R.L = false;
                    }
                    da1Var.finishFragment();
                }
            }
            if (aa1Var.n != null) {
                if (da1Var.K) {
                    ba1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = da1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            da1Var.V = null;
                        }
                        int i4 = da1Var.T;
                        if (i4 == 0 && da1Var.U == 0) {
                            int i5 = a2.h;
                            da1Var.U = i5;
                            da1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = da1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    da1Var.U = 0;
                                    da1Var.T = 0;
                                } else {
                                    da1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                da1Var.U = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    da1Var.U = i6;
                                } else {
                                    da1Var.T = i6;
                                }
                            } else {
                                da1Var.U = i6;
                                da1Var.T = i6;
                            }
                        }
                        da1Var.K0();
                        da1Var.B0();
                        return false;
                    }
                } else {
                    ba1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        jr5Var2 = ((e) da1Var).parentLayout;
                        if (jr5Var2 != null) {
                            jr5Var3 = ((e) da1Var).parentLayout;
                            if (jr5Var3.getFragmentStack().size() >= 2) {
                                jr5Var4 = ((e) da1Var).parentLayout;
                                List fragmentStack = jr5Var4.getFragmentStack();
                                jr5Var5 = ((e) da1Var).parentLayout;
                                e eVar = (e) fragmentStack.get(jr5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof yv1) {
                                    da1Var.finishFragment();
                                    ((yv1) eVar).w8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && da1Var.R != null) {
                        da1Var.finishFragment();
                        da1Var.R.w8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
