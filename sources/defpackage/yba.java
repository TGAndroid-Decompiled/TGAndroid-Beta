package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yba extends jf9 {
    public final ArrayList c = new ArrayList();
    public final cca d;

    public yba(cca ccaVar) {
        this.d = ccaVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        cca ccaVar = this.d;
        bca bcaVar = ccaVar.I;
        int i = 0;
        if (ccaVar.U) {
            arrayList.add(new vba(0));
            arrayList.add(new vba(6));
        } else {
            arrayList.add(new vba(0));
            if (bcaVar != null) {
                qba qbaVar = bcaVar.s;
                boolean z = bcaVar.j;
                if (bcaVar.b() <= 0 && (z || (!bcaVar.e && !bcaVar.m))) {
                    if (!TextUtils.isEmpty(qbaVar.c)) {
                        arrayList.add(new vba(7));
                    } else if (z) {
                        arrayList.add(new vba(5));
                    } else if (bcaVar.a > 0) {
                        if (qbaVar.b) {
                            arrayList.add(new vba(8));
                        } else {
                            arrayList.add(new vba(10));
                        }
                    } else {
                        arrayList.add(new vba(5));
                    }
                }
            }
            if (bcaVar != null) {
                ArrayList arrayList2 = bcaVar.g;
                ArrayList arrayList3 = bcaVar.i;
                if (bcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new vba((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new vba((zrc) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (bcaVar != null) {
                if (!bcaVar.e && !bcaVar.m) {
                    if (bcaVar.k) {
                        arrayList.add(new vba(11));
                    } else {
                        qba qbaVar2 = bcaVar.s;
                        if (bcaVar.b() < bcaVar.a && TextUtils.isEmpty(qbaVar2.c) && !qbaVar2.b) {
                            arrayList.add(new vba(12));
                        }
                    }
                } else if (bcaVar.b() <= 0) {
                    arrayList.add(new vba(6));
                } else {
                    arrayList.add(new vba(4));
                }
            }
        }
        arrayList.add(new vba(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((vba) this.c.get(i)).a;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        cic cicVar;
        long j;
        tub tubVar;
        qzc qzcVar;
        long j2;
        TL_stories.StoryItem storyItem;
        byte b;
        boolean z;
        boolean z2;
        String str;
        long j3;
        boolean z3;
        float f;
        byte b2;
        long j4;
        TL_stories.StoryItem storyItem2;
        byte b3;
        boolean z4;
        float f2;
        String str2;
        TLRPC.Message message;
        if (kg9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                vba vbaVar = (vba) arrayList.get(i);
                sb9 sb9Var = (sb9) kg9Var.a;
                zrc zrcVar = vbaVar.b;
                TL_stories.StoryReaction storyReaction = vbaVar.c;
                if (zrcVar != null) {
                    if (zrcVar instanceof csc) {
                        cicVar = zrcVar.peer_id;
                    } else if ((zrcVar instanceof bsc) && (message = zrcVar.message) != null) {
                        cicVar = message.peer_id;
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.user_id = zrcVar.user_id;
                        cicVar = tLObject;
                    }
                } else if (storyReaction != null) {
                    cic cicVar2 = storyReaction.peer_id;
                    cicVar = cicVar2;
                    if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message2 = storyReaction.message;
                        cicVar = cicVar2;
                        if (message2 != null) {
                            cicVar = message2.peer_id;
                        }
                    }
                } else {
                    cicVar = null;
                }
                long n = fj3.n(cicVar);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                cca ccaVar = this.d;
                int i3 = ccaVar.w;
                if (i2 >= 0) {
                    qzcVar = gj7.w1(i3).b2(Long.valueOf(n));
                    j = n;
                    tubVar = null;
                } else {
                    tub O0 = gj7.w1(i3).O0(Long.valueOf(-n));
                    j = n;
                    tubVar = O0;
                    qzcVar = null;
                }
                boolean remove = ccaVar.J.p.remove(Long.valueOf(j));
                if (zrcVar != null) {
                    TLRPC.Reaction reaction = zrcVar.reaction;
                    if (reaction != null && (str2 = id9.e(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (zrcVar instanceof csc) {
                        f = 1.0f;
                        b2 = 11;
                        sb9Var.c(qzcVar, null, null, z3, 0L, zrcVar.story, false, true, remove);
                    } else {
                        f = 1.0f;
                        b2 = 11;
                        TLRPC.Reaction reaction2 = null;
                        qzc qzcVar2 = qzcVar;
                        if (zrcVar instanceof bsc) {
                            TLRPC.Message message3 = zrcVar.message;
                            if (message3 != null) {
                                j4 = message3.date;
                            } else {
                                j4 = j3;
                            }
                            ica icaVar = ccaVar.H;
                            if (icaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = icaVar.a;
                            }
                            sb9Var.c(qzcVar2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = zrcVar.reaction;
                            }
                            sb9Var.c(qzcVar2, null, reaction2, z3, zrcVar.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((vba) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    sb9Var.a = z4;
                    if (ccaVar.b(zrcVar)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    sb9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                qzc qzcVar3 = qzcVar;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = id9.e(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        sb9Var.c(qzcVar3, tubVar, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        sb9Var.c(qzcVar3, tubVar, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        ica icaVar2 = ccaVar.H;
                        if (icaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = icaVar2.a;
                        }
                        sb9Var.c(qzcVar3, tubVar, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((vba) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    sb9Var.a = z;
                    sb9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        int i2;
        kd6 kd6Var;
        cca ccaVar = this.d;
        int i3 = ccaVar.w;
        x73 x73Var = ccaVar.s;
        switch (i) {
            case 0:
                kd6Var = new wba(this, ccaVar.getContext(), (byte) 0);
                break;
            case 1:
                ac7 ac7Var = sb9.L;
                kd6Var = new xba(i3, x73Var, this, ccaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                kd6Var = new wba(this, ccaVar.getContext(), (byte) 1);
                break;
            case 3:
                kd6Var = new so4(ccaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                kp4 kp4Var = new kp4(ccaVar.getContext(), x73Var);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(28);
                kp4Var.x = false;
                kd6Var = kp4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (ccaVar.J.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                o42 o42Var = new o42(i2, x73Var, this, ccaVar.getContext());
                vxa vxaVar = o42Var.d;
                if (i == 7) {
                    vxaVar.setVisibility(8);
                    o42Var.setSubtitle(ki6.M0(2131747736, null));
                } else if (i == 8) {
                    vxaVar.setVisibility(8);
                    o42Var.setSubtitle(ki6.M0(2131747791, null));
                } else if (i == 10) {
                    vxaVar.setVisibility(0);
                    vxaVar.setText(ki6.M0(2131745118, null));
                    o42Var.setSubtitle(ki6.M0(2131745120, null));
                } else if (ccaVar.J.j) {
                    vxaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131750794, null)));
                    boolean T3 = gj7.w1(i3).T3();
                    kd6 kd6Var2 = o42Var.e;
                    if (!T3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) nm.S2(ki6.M0(2131750793, null), -1, 0, new i7a(ccaVar, (byte) 6), null));
                        String M0 = ki6.M0(2131748649, null);
                        i7a i7aVar = new i7a(ccaVar, (byte) 6);
                        ((LinearLayout.LayoutParams) kd6Var2.getLayoutParams()).topMargin = nm.M(12.0f);
                        TextView textView = new TextView(o42Var.getContext());
                        textView.setText(M0);
                        int i4 = aje.Bi;
                        wie wieVar = o42Var.n;
                        cke.X(textView, i4, wieVar);
                        textView.setPadding(nm.M(45.0f), nm.M(12.0f), nm.M(45.0f), nm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 15.0f);
                        am8 am8Var = new am8(o42Var.getContext(), (byte) 18);
                        am8Var.setOnClickListener(new dja(i7aVar, (byte) 17));
                        int M = nm.M(8.0f);
                        int i5 = aje.xi;
                        int u0 = aje.u0(i5, wieVar);
                        int p = ro2.p(aje.u0(i4, wieVar), 30);
                        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
                        yje M2 = cke.M(i5);
                        yje g = cke.g(i4, 30);
                        am8Var.setBackground(h0);
                        cke.j(am8Var, h0, M2, g, wieVar);
                        cxh.b(am8Var, 0.05f, 1.5f);
                        am8Var.addView(textView);
                        oje ojeVar = o42Var.a;
                        ojeVar.setClipChildren(false);
                        ojeVar.addView(am8Var, nqh.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    kd6Var2.setText(spannableStringBuilder);
                } else {
                    vxaVar.setVisibility(0);
                    if (ccaVar.J.f) {
                        vxaVar.setText(ki6.M0(2131747744, null));
                        o42Var.setSubtitle(ki6.M0(2131747742, null));
                    } else {
                        vxaVar.setText(ki6.M0(2131747701, null));
                        o42Var.setSubtitle(ki6.M0(2131747700, null));
                    }
                }
                o42Var.e(false, false);
                kd6Var = o42Var;
                break;
            case 6:
                kp4 kp4Var2 = new kp4(ccaVar.getContext(), x73Var);
                kp4Var2.setIsSingleCell(true);
                kp4Var2.setIgnoreHeightCheck(true);
                kp4Var2.setItemsCount(20);
                kp4Var2.setViewType(28);
                kp4Var2.x = false;
                kd6Var = kp4Var2;
                break;
            case 11:
            case 12:
                kd6 kd6Var3 = new kd6(ccaVar.getContext(), null);
                kd6Var3.setTextSize(1, 13.0f);
                cke.X(kd6Var3, aje.s6, x73Var);
                cke.G(kd6Var3, aje.D6, x73Var);
                int M3 = nm.M(16.0f);
                int M4 = nm.M(21.0f);
                kd6Var3.setPadding(M4, M3, M4, M3);
                kd6Var3.setMaxLines(Integer.MAX_VALUE);
                kd6Var3.setGravity(17);
                kd6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    kd6Var3.setText(nm.S2(ki6.M0(2131743896, null), -1, 0, new i7a(this, (byte) 5), null));
                } else {
                    kd6Var3.setText(ki6.M0(2131745119, null));
                }
                kd6Var3.setLayoutParams(new wf9(-1, -2));
                kd6Var = kd6Var3;
                break;
        }
        return new kg9(kd6Var);
    }
}
