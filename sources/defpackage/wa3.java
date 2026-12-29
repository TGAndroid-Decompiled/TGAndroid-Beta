package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class wa3 extends ma {
    public final byte d;
    public final Object e;

    public wa3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.d) {
            case 0:
                ta3 ta3Var = (ta3) ((ya3) this.e).n3.get(ci9Var.b());
                int i = ta3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && ta3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = ci9Var.f;
                if (i2 != 2 && i2 != 0) {
                    return true;
                }
                return false;
            case 2:
                int i3 = ci9Var.f;
                if (i3 == 1 || i3 == 2 || i3 == 4) {
                    return true;
                }
                return false;
            case 3:
                int i4 = ci9Var.f;
                if (i4 == 4 || i4 == 3 || i4 == 5) {
                    return true;
                }
                return false;
            case 4:
                return false;
            default:
                int i5 = ci9Var.f;
                if (i5 == 1 || i5 == 2 || i5 == 4 || i5 == 6) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ya3) obj).n3.size();
            case 1:
                return ((nt) obj).h.size();
            case 2:
                return ((w71) obj).c.size();
            case 3:
                return ((of6) obj).s.size();
            case 4:
                return ((ne9) obj).d.size();
            default:
                return ((SaveToGallerySettingsActivity) obj).s.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ta3) ((ya3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nt) obj).h;
                if (i >= 0 && i < arrayList.size()) {
                    return ((mt) arrayList.get(i)).a;
                }
                return 0;
            case 2:
                return ((v71) ((w71) obj).c.get(i)).a;
            case 3:
                ArrayList arrayList2 = ((of6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    return ((if6) arrayList2.get(i)).a;
                }
                return 2;
            case 4:
                return ((ee9) ((ne9) obj).d.get(i)).a;
            default:
                return ((d3a) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        String m;
        boolean z4;
        float f2;
        float f3;
        int i2;
        boolean z5;
        boolean z6;
        CharSequence charSequence;
        Boolean bool = null;
        String str = null;
        bool = null;
        int i3 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        i3 = 0;
        boolean z10 = true;
        switch (this.d) {
            case 0:
                ya3 ya3Var = (ya3) this.e;
                ArrayList arrayList = ya3Var.n3;
                int b = ci9Var.b();
                View view = ci9Var.a;
                ta3 ta3Var = (ta3) arrayList.get(b);
                int i4 = ci9Var.f;
                if (i4 == 0) {
                    t71 t71Var = (t71) view;
                    if (ya3Var.r3 != null) {
                        t71Var.e(ya3Var.u3, ya3Var.i3, ya3Var.s3);
                    }
                    ya3Var.i3 = false;
                    return;
                } else if (i4 == 1) {
                    ((ab3) view).a.setText(ta3Var.f);
                    return;
                } else if (i4 == 2) {
                    ra3 ra3Var = (ra3) view;
                    int i5 = ta3Var.d;
                    int i6 = ta3Var.e;
                    int i7 = ta3Var.c;
                    CharSequence charSequence2 = ta3Var.f;
                    String str2 = ta3Var.g;
                    int i8 = i + 1;
                    if (i8 < b() && ((ta3) arrayList.get(i8)).a == i4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = ra3Var.a;
                    if (i7 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = yle.I.o();
                        xc7 xc7Var = new xc7((byte) 1);
                        xc7Var.b(i5, i6);
                        xc7Var.b = o;
                        imageView.setBackground(xc7Var);
                        imageView.setImageResource(i7);
                    }
                    ra3Var.b.setText(charSequence2);
                    ra3Var.d.setText(str2);
                    ra3Var.e = z;
                    ra3Var.setWillNotDraw(!z);
                    int i9 = ta3Var.h;
                    if (i9 >= 0) {
                        xa3[] xa3VarArr = ya3Var.r3;
                        if (i9 >= xa3VarArr.length || xa3VarArr[i9].c > 0) {
                            bool = Boolean.valueOf(ya3Var.t3[i9]);
                        }
                    }
                    ImageView imageView2 = ra3Var.c;
                    if (bool == null) {
                        imageView2.setVisibility(8);
                        return;
                    }
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (bool.booleanValue()) {
                        f = 0.0f;
                    } else {
                        f = 180.0f;
                    }
                    animate.rotation(f).setDuration(360L).setInterpolator(i63.h).start();
                    return;
                } else if (i4 == 3) {
                    ((fje) view).setText(ta3Var.f);
                    return;
                } else if (i4 == 4) {
                    ((bm5) view).setText(ta3Var.f);
                    return;
                } else if (i4 == 5) {
                    ((pie) view).k(ta3Var.f.toString(), false);
                    return;
                } else if (i4 == 6) {
                    ((za3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                if (i >= 0 && i < ((nt) this.e).h.size()) {
                    mt mtVar = (mt) ((nt) this.e).h.get(i);
                    int i10 = i + 1;
                    if (i10 < ((nt) this.e).h.size() && ((mt) ((nt) this.e).h.get(i10)).a == mtVar.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i11 = ci9Var.f;
                    if (i11 == 0) {
                        ((bm5) ci9Var.a).setText(mtVar.c);
                        return;
                    } else if (i11 == 2) {
                        fje fjeVar = (fje) ci9Var.a;
                        if (TextUtils.isEmpty(mtVar.c)) {
                            fjeVar.setFixedSize(12);
                            fjeVar.setText(null);
                            return;
                        }
                        fjeVar.setFixedSize(0);
                        fjeVar.setText(mtVar.c);
                        return;
                    } else if (i11 == 1) {
                        tie tieVar = (tie) ci9Var.a;
                        byte b2 = mtVar.d;
                        if (b2 == 1) {
                            z3 = ((nt) this.e).d.keep_archived_unmuted;
                            tieVar.setCheckBoxIcon(0);
                        } else if (b2 == 4) {
                            z3 = ((nt) this.e).d.keep_archived_folders;
                            tieVar.setCheckBoxIcon(0);
                        } else if (b2 == 7) {
                            nt ntVar = (nt) this.e;
                            boolean z11 = ntVar.d.archive_and_mute_new_noncontact_peers;
                            if (!ntVar.getUserConfig().p() && !((nt) this.e).getMessagesController().r4.d1.f) {
                                i3 = 2131232544;
                            }
                            tieVar.setCheckBoxIcon(i3);
                            z3 = z11;
                        } else {
                            return;
                        }
                        tieVar.f(mtVar.c, z3, z2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                w71 w71Var = (w71) this.e;
                ArrayList arrayList2 = w71Var.c;
                if (((v71) arrayList2.get(i)).a == 2) {
                    q9f q9fVar = (q9f) ci9Var.a;
                    o71 o71Var = ((v71) arrayList2.get(i)).c;
                    TLObject f22 = w71Var.getMessagesController().f2(o71Var.a);
                    if (f22 instanceof k2d) {
                        k2d k2dVar = (k2d) f22;
                        if (k2dVar.self) {
                            m = fj6.M0(2131745430, null);
                        } else {
                            m = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                        }
                        str = m;
                    } else if (f22 instanceof bxb) {
                        str = ((bxb) f22).title;
                    }
                    q9fVar.setSelfAsSavedMessages(true);
                    String f4 = q71.f(o71Var.b);
                    if (i == arrayList2.size() - 1 || ((v71) arrayList2.get(i + 1)).a == 2) {
                        z9 = true;
                    }
                    q9fVar.e(f22, str, f4, z9);
                    return;
                }
                return;
            case 3:
                ArrayList arrayList3 = ((of6) this.e).s;
                if (i >= 0 && i < arrayList3.size()) {
                    if6 if6Var = (if6) arrayList3.get(i);
                    int i12 = ci9Var.f;
                    View view2 = ci9Var.a;
                    if (i12 == 0) {
                        ((bm5) view2).setText(if6Var.c);
                        return;
                    } else if (i12 == 1) {
                        ((mf6) view2).a();
                        return;
                    } else if (i12 == 2) {
                        fje fjeVar2 = (fje) view2;
                        String str3 = if6Var.c;
                        if (TextUtils.isEmpty(str3)) {
                            fjeVar2.setFixedSize(12);
                        } else {
                            fjeVar2.setFixedSize(0);
                        }
                        fjeVar2.setText(str3);
                        fjeVar2.setContentDescription(str3);
                        fjeVar2.setBackground(null);
                        return;
                    } else if (i12 != 3 && i12 != 4) {
                        if (i12 == 5) {
                            pie pieVar = (pie) view2;
                            if (if6Var.f) {
                                pieVar.l(if6Var.c, mk7.g1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i13 = i + 1;
                        if (i13 < arrayList3.size() && ((if6) arrayList3.get(i13)).a != 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        nf6 nf6Var = (nf6) view2;
                        Switch r2 = nf6Var.f;
                        ImageView imageView3 = nf6Var.e;
                        vo voVar = nf6Var.d;
                        ImageView imageView4 = nf6Var.a;
                        yb ybVar = nf6Var.c;
                        int i14 = if6Var.a;
                        String str4 = if6Var.c;
                        int i15 = if6Var.e;
                        ki2 ki2Var = nf6Var.h;
                        if (i14 == 3) {
                            ki2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(if6Var.d);
                            ybVar.setText(str4);
                            if (Integer.bitCount(i15) > 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            nf6Var.w = z5;
                            if (z5) {
                                nf6Var.c(if6Var, false);
                                voVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                voVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            ybVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(tuh.e(i15), false);
                            if (Integer.bitCount(i15) > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            nf6Var.r = z6;
                        } else {
                            ki2Var.setVisibility(0);
                            ki2Var.a(tuh.e(i15), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            voVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            ybVar.setText(str4);
                            float M = nm.M(41.0f);
                            if (fj6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            ybVar.setTranslationX(M * f2);
                            nf6Var.w = false;
                            nf6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nf6Var.b.getLayoutParams();
                        if (if6Var.a == 3) {
                            if (fj6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = nm.M(f3);
                        nf6Var.n = z4;
                        if (z4 || nf6Var.r) {
                            z10 = false;
                        }
                        nf6Var.setWillNotDraw(z10);
                        nf6Var.b(tuh.f(), false);
                        return;
                    }
                }
                return;
            case 4:
                int i16 = ci9Var.f;
                if (i16 == 0 || i16 == 3) {
                    le9 le9Var = (le9) ci9Var.a;
                    le9Var.setScaleX(1.0f);
                    le9Var.setScaleY(1.0f);
                    le9Var.d(i, ((ee9) ((ne9) this.e).d.get(i)).c);
                    return;
                }
                return;
            default:
                View view3 = ci9Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList4 = saveToGallerySettingsActivity.s;
                if (((d3a) arrayList4.get(i)).a == 1) {
                    pie pieVar2 = (pie) view3;
                    if (saveToGallerySettingsActivity.w.size() > 0) {
                        z7 = true;
                    }
                    pieVar2.setNeedDivider(z7);
                    return;
                } else if (((d3a) arrayList4.get(i)).a == 6) {
                    tie tieVar2 = (tie) view3;
                    g3a k0 = saveToGallerySettingsActivity.k0();
                    if (i == saveToGallerySettingsActivity.e) {
                        tieVar2.f(fj6.M0(2131745449, null), k0.a, true);
                        int i17 = yle.Uj;
                        tieVar2.c(saveToGallerySettingsActivity.getThemedColor(i17), 2131232153);
                        saveToGallerySettingsActivity.j0(tieVar2, i17);
                        return;
                    }
                    tieVar2.f(fj6.M0(2131745442, null), k0.b, false);
                    int i18 = yle.Rj;
                    tieVar2.c(saveToGallerySettingsActivity.getThemedColor(i18), 2131232156);
                    saveToGallerySettingsActivity.j0(tieVar2, i18);
                    return;
                } else if (((d3a) arrayList4.get(i)).a == 7) {
                    fje fjeVar3 = (fje) view3;
                    if (i == saveToGallerySettingsActivity.h) {
                        long j = saveToGallerySettingsActivity.k0().c;
                        if (saveToGallerySettingsActivity.c != null) {
                            fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintCurrent", null, 2131745445, new Object[0]));
                            return;
                        }
                        int i19 = saveToGallerySettingsActivity.a;
                        if (i19 == 1) {
                            fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintUser", null, 2131745443, new Object[0]));
                            return;
                        } else if (i19 == 4) {
                            fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintChannels", null, 2131745446, new Object[0]));
                            return;
                        } else if (i19 == 2) {
                            fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintGroup", null, 2131745444, new Object[0]));
                            return;
                        } else {
                            return;
                        }
                    }
                    fjeVar3.setText(((d3a) arrayList4.get(i)).d);
                    return;
                } else if (((d3a) arrayList4.get(i)).a == 5) {
                    ((bm5) view3).setText(((d3a) arrayList4.get(i)).d);
                    return;
                } else if (((d3a) arrayList4.get(i)).a == 2) {
                    q9f q9fVar2 = (q9f) view3;
                    f3a f3aVar = ((d3a) arrayList4.get(i)).c;
                    Object f23 = saveToGallerySettingsActivity.getMessagesController().f2(f3aVar.d);
                    if (f23 instanceof k2d) {
                        k2d k2dVar2 = (k2d) f23;
                        if (k2dVar2.self) {
                            charSequence = fj6.M0(2131745430, null);
                        } else {
                            charSequence = jx2.m(0, k2dVar2.first_name, k2dVar2.last_name);
                        }
                    } else if (f23 instanceof bxb) {
                        charSequence = ((bxb) f23).title;
                    } else {
                        charSequence = null;
                    }
                    q9fVar2.setSelfAsSavedMessages(true);
                    StringBuilder sb = new StringBuilder();
                    if (f3aVar.a()) {
                        if (f3aVar.a) {
                            sb.append(fj6.M0(2131745449, null));
                        }
                        if (f3aVar.b) {
                            if (sb.length() != 0) {
                                sb.append(", ");
                            }
                            long j2 = f3aVar.c;
                            if (j2 > 0 && j2 < 4194304000L) {
                                sb.append(fj6.a0("SaveToGalleryVideosUpTo", null, 2131745441, nm.j0(j2, true, false)));
                            } else {
                                sb.append(fj6.a0("SaveToGalleryVideos", null, 2131745442, new Object[0]));
                            }
                        }
                    } else {
                        sb.append(fj6.M0(2131745450, null));
                    }
                    if (i == arrayList4.size() - 1 || ((d3a) arrayList4.get(i + 1)).a == 2) {
                        z8 = true;
                    }
                    q9fVar2.e(f23, charSequence, sb, z8);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        pie pieVar;
        View fjeVar;
        View view;
        int i2;
        View view2;
        View nf6Var;
        View view3;
        tie tieVar;
        int i3;
        float f;
        TLObject O0;
        tma tmaVar;
        byte b = this.d;
        View view4 = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                ya3 ya3Var = (ya3) obj;
                ule uleVar = ya3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            pieVar = new ra3(ya3Var.z3, ya3Var.getContext());
                                        } else {
                                            View h82Var = new h82(ya3Var.getContext(), (byte) 6);
                                            int i4 = yle.X5;
                                            int i5 = ya3.A3;
                                            ane.h(i4, ya3Var.r2, h82Var);
                                            pieVar = h82Var;
                                        }
                                    } else {
                                        ?? view5 = new View(ya3Var.getContext());
                                        view5.a = new Path();
                                        Paint paint = new Paint(1);
                                        view5.b = paint;
                                        view5.c = true;
                                        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(-0.66f), 251658240);
                                        paint.setColor(yle.v0(null, yle.X5, false));
                                        pieVar = view5;
                                    }
                                } else {
                                    pie pieVar2 = new pie(ya3Var.getContext());
                                    ane.W(pieVar2.getTextView(), yle.j7, uleVar);
                                    ane.h(yle.X5, uleVar, pieVar2);
                                    pieVar = pieVar2;
                                }
                            } else {
                                View bm5Var = new bm5(ya3Var.getContext());
                                ane.h(yle.X5, uleVar, bm5Var);
                                pieVar = bm5Var;
                            }
                        } else {
                            pieVar = new fje(ya3Var.getContext());
                        }
                    } else {
                        Context context = ya3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        ane.X(textView, yle.s6, null);
                        frameLayout.addView(textView, euh.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        pieVar = frameLayout;
                    }
                } else {
                    Context context2 = ya3Var.getContext();
                    int[] iArr = bb3.s;
                    va3 va3Var = new va3(this, context2, iArr.length, iArr, bb3.w);
                    ya3Var.y3 = va3Var;
                    va3Var.setInterceptTouch(false);
                    View view6 = ya3Var.y3;
                    view6.setTag(-33024);
                    pieVar = view6;
                }
                return new ci9(pieVar);
            case 1:
                nt ntVar = (nt) obj;
                if (i == 0) {
                    fjeVar = new bm5(ntVar.getParentActivity());
                } else if (i == 1) {
                    fjeVar = new tie(ntVar.getParentActivity());
                } else {
                    fjeVar = new fje(ntVar.getParentActivity());
                }
                return new ci9(fjeVar);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                i2 = -2;
                                view = null;
                                return zt6.i(view, view, -1, i2);
                            }
                            pie pieVar3 = new pie(viewGroup.getContext());
                            pieVar3.k(fj6.M0(2131747447, null), false);
                            pieVar3.g(-1, yle.j7);
                            ane.h(yle.X5, null, pieVar3);
                            view2 = pieVar3;
                        } else {
                            view2 = new tma(viewGroup.getContext(), (y69) null);
                        }
                    } else {
                        View q9fVar = new q9f(4, 0, null, viewGroup.getContext(), false, false);
                        ane.h(yle.X5, null, q9fVar);
                        view = q9fVar;
                        i2 = -2;
                        return zt6.i(view, view, -1, i2);
                    }
                } else {
                    pie pieVar4 = new pie(viewGroup.getContext());
                    pieVar4.o(2131232114, fj6.M0(2131747455, null), true);
                    pieVar4.g(yle.p6, yle.o6);
                    ane.h(yle.X5, null, pieVar4);
                    view2 = pieVar4;
                }
                view = view2;
                i2 = -2;
                return zt6.i(view, view, -1, i2);
            case 3:
                of6 of6Var = (of6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    nf6Var = new bm5(context3);
                } else if (i == 1) {
                    nf6Var = new mf6(of6Var, context3);
                } else if (i == 2) {
                    nf6Var = new fje(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        nf6Var = new pie(23, null, context3, false, true);
                    } else {
                        nf6Var = null;
                    }
                } else {
                    nf6Var = new nf6(of6Var, context3);
                }
                return new ci9(nf6Var);
            case 4:
                ne9 ne9Var = (ne9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view3 = new le9(ne9Var, ne9Var.getContext());
                    } else {
                        ne9Var.W = new p8a(ne9Var, ne9Var.getContext());
                        g73 g73Var = new g73(ne9Var, ne9Var.getContext());
                        ne9Var.z0 = g73Var;
                        g73Var.setImageResource(2131232340);
                        ne9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = ne9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            ane.s(ne9Var.z0, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            ne9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        g73 g73Var2 = ne9Var.z0;
                        int M = nm.M(28.0f);
                        int i6 = yle.c6;
                        ane.R(g73Var2, yle.g0(M, 0, so2.p(yle.v0(null, i6, false), 40)), null, ane.g(i6, 40), null);
                        ne9Var.z0.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
                        ne9Var.z0.setContentDescription(fj6.M0(2131754879, null));
                        ne9Var.W.addView(ne9Var.z0, euh.e(30, 30, 17));
                        ne9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final wa3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view7) {
                                byte b3 = r2;
                                wa3 wa3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view7.getLocationOnScreen(new int[2]);
                                        view7.getMeasuredWidth();
                                        view7.getMeasuredHeight();
                                        new dv8(((ne9) wa3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((ne9) wa3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view3 = ne9Var.W;
                    }
                } else {
                    ne9Var.V = new FrameLayout(ne9Var.getContext());
                    iv8 iv8Var = new iv8(0, null, ne9Var.getContext());
                    ne9Var.y0 = iv8Var;
                    int v0 = yle.v0(null, yle.z8, false);
                    int i7 = yle.b5;
                    iv8Var.setColor(so2.f(0.7f, v0, yle.v0(null, i7, false)));
                    ane.s(ne9Var.y0, i7, null, PorterDuff.Mode.MULTIPLY);
                    ne9Var.y0.setScaleX(0.0f);
                    ne9Var.y0.setScaleY(0.0f);
                    ne9Var.y0.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
                    ne9Var.V.addView(ne9Var.y0, euh.e(26, 26, 17));
                    ne9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final wa3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view7) {
                            byte b3 = r2;
                            wa3 wa3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view7.getLocationOnScreen(new int[2]);
                                    view7.getMeasuredWidth();
                                    view7.getMeasuredHeight();
                                    new dv8(((ne9) wa3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((ne9) wa3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view3 = ne9Var.V;
                }
                int topOffset = ((ne9Var.getLayoutParams().height - ((int) ne9Var.getTopOffset())) - ne9Var.getPaddingTop()) - ne9Var.getPaddingBottom();
                view3.setLayoutParams(new oh9(topOffset - nm.M(12.0f), topOffset));
                return new ci9(view3);
            default:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        pie pieVar5 = new pie(viewGroup.getContext());
                        pieVar5.o(2131232114, fj6.M0(2131747455, null), true);
                        pieVar5.g(yle.p6, yle.o6);
                        ane.h(yle.X5, null, pieVar5);
                        tieVar = pieVar5;
                        view4 = tieVar;
                        i3 = -2;
                        break;
                    case 2:
                        q9f q9fVar2 = new q9f(4, 0, null, viewGroup.getContext(), false, false);
                        ane.h(yle.X5, null, q9fVar2);
                        view4 = q9fVar2;
                        i3 = -2;
                        break;
                    case 3:
                        tieVar = new tma(viewGroup.getContext(), (y69) null);
                        view4 = tieVar;
                        i3 = -2;
                        break;
                    case 4:
                        pie pieVar6 = new pie(viewGroup.getContext());
                        pieVar6.k(fj6.M0(2131747447, null), false);
                        pieVar6.g(-1, yle.j7);
                        ane.h(yle.X5, null, pieVar6);
                        tieVar = pieVar6;
                        view4 = tieVar;
                        i3 = -2;
                        break;
                    case 5:
                        bm5 bm5Var2 = new bm5(viewGroup.getContext());
                        ane.h(yle.X5, null, bm5Var2);
                        tieVar = bm5Var2;
                        view4 = tieVar;
                        i3 = -2;
                        break;
                    case 6:
                        tie tieVar2 = new tie(viewGroup.getContext());
                        ane.h(yle.X5, null, tieVar2);
                        tieVar = tieVar2;
                        view4 = tieVar;
                        i3 = -2;
                        break;
                    case 7:
                        view4 = new fje(viewGroup.getContext());
                        i3 = -2;
                        break;
                    case 8:
                        LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        w8a w8aVar = new w8a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout2 = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        e3a e3aVar = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar.setTextSize(nm.M(13.0f));
                        e3aVar.setText(nm.j0(524288L, true, false));
                        frameLayout2.addView(e3aVar, euh.e(-2, -2, 83));
                        e3a e3aVar2 = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar2.setTextSize(nm.M(13.0f));
                        frameLayout2.addView(e3aVar2, euh.e(-2, -2, 81));
                        e3a e3aVar3 = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar3.setTextSize(nm.M(13.0f));
                        e3aVar3.setText(nm.j0(4194304000L, true, false));
                        frameLayout2.addView(e3aVar3, euh.e(-2, -2, 85));
                        long j = 4194304000L;
                        linearLayout.addView(frameLayout2, euh.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(w8aVar, euh.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.k0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        w8aVar.setReportChanges(true);
                        long j3 = j;
                        w8aVar.setDelegate(new vn2((byte) 16, this, w8aVar, e3aVar, e3aVar2, e3aVar3, false));
                        if (((float) j3) > 7.340032E7f) {
                            f = h50.B((float) (j3 - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                        } else {
                            f = (((float) (j3 - 524288)) / 1.0433331E8f) * 0.7f;
                        }
                        w8aVar.setProgress(f);
                        w8aVar.y.o(false, w8aVar.getProgress());
                        ane.h(yle.X5, null, linearLayout);
                        view4 = linearLayout;
                        i3 = -2;
                        break;
                    case 9:
                        p9f p9fVar = new p9f(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (gj3.D(saveToGallerySettingsActivity.b)) {
                            O0 = mk7.w1(SaveToGallerySettingsActivity.h0(saveToGallerySettingsActivity)).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            O0 = mk7.w1(SaveToGallerySettingsActivity.i0(saveToGallerySettingsActivity)).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        p9fVar.a(null, O0);
                        ane.h(yle.X5, saveToGallerySettingsActivity.getResourceProvider(), p9fVar);
                        tmaVar = p9fVar;
                        view4 = tmaVar;
                        i3 = -2;
                        break;
                    case 10:
                        tmaVar = new tma(viewGroup.getContext(), (y69) null);
                        view4 = tmaVar;
                        i3 = -2;
                        break;
                    default:
                        i3 = -2;
                        break;
                }
                return zt6.i(view4, view4, -1, i3);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        int b;
        switch (this.d) {
            case 4:
                ArrayList arrayList = ((ne9) this.e).d;
                int i = ci9Var.f;
                if ((i == 0 || i == 3) && (b = ci9Var.b()) >= 0 && b < arrayList.size()) {
                    ((le9) ci9Var.a).f(((ee9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
