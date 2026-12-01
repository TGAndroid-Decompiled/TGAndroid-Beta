package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xh1 extends pb9 {
    public final ki1 c;

    public xh1(ki1 ki1Var) {
        this.c = ki1Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.S;
    }

    @Override
    public final int d(int i) {
        ki1 ki1Var = this.c;
        if (i == ki1Var.T) {
            return 0;
        }
        if (i == ki1Var.X) {
            return 2;
        }
        if (i == ki1Var.a0) {
            return 1;
        }
        if (i == ki1Var.U) {
            return 3;
        }
        if (i == ki1Var.c0) {
            return 4;
        }
        if (i != ki1Var.V && i != ki1Var.d0 && i != ki1Var.g0 && i != ki1Var.i0 && i != ki1Var.k0) {
            if (i != ki1Var.Y && i != ki1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        ki1 ki1Var = this.c;
        long j = ki1Var.a;
        int i7 = vc9Var.f;
        View view = vc9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                iqb iqbVar = (iqb) view;
                                iqbVar.setFixedSize(0);
                                if (i == ki1Var.b0) {
                                    iqbVar.setFixedSize(12);
                                    iqbVar.setText("");
                                    return;
                                } else if (i == ki1Var.W) {
                                    iqbVar.setText(ue6.M0(2131752268, null));
                                    return;
                                } else if (i == ki1Var.Z) {
                                    iqbVar.setText(ue6.M0(ki1Var.Q0(), null));
                                    return;
                                } else if (i == ki1Var.e0) {
                                    iqbVar.setText(ue6.M0(ki1Var.N0(), null));
                                    return;
                                } else if (i == ki1Var.h0) {
                                    iqbVar.setText(ue6.M0(ki1Var.H0(), null));
                                    return;
                                } else if (i == ki1Var.j0) {
                                    iqbVar.setText(ue6.M0(ki1Var.D0(), null));
                                    return;
                                } else if (i == ki1Var.l0) {
                                    iqbVar.setText(ue6.M0(ki1Var.O0(), null));
                                    return;
                                } else if (i == 0) {
                                    iqbVar.setText("");
                                    iqbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        yh1 yh1Var = (yh1) view;
                        yh1Var.e = false;
                        ara araVar = yh1Var.a;
                        yh1Var.setWillNotDraw(true);
                        if (i == ki1Var.V) {
                            i6 = ((e) ki1Var).currentAccount;
                            yh1Var.a(i6, ki1Var.f, true);
                            araVar.l(ue6.M0(2131752267, null), false);
                            if (ki1Var.b < ki1Var.getMessagesController().l4.e2.f()) {
                                yh1Var.e(ki1Var.getMessagesController().l4.e2.f());
                            } else {
                                yh1Var.e(0);
                            }
                            yh1Var.c(ki1Var.n, false, false);
                            return;
                        } else if (i == ki1Var.d0) {
                            i5 = ((e) ki1Var).currentAccount;
                            yh1Var.a(i5, ki1Var.s, false);
                            araVar.l(ue6.M0(2131752281, null), false);
                            if (ki1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yh1Var.e = z;
                            yh1Var.setWillNotDraw(!z);
                            if (ki1Var.b < ki1Var.M0()) {
                                yh1Var.e(ki1Var.M0());
                            } else {
                                yh1Var.e(0);
                            }
                            yh1Var.c(ki1Var.x, false, false);
                            return;
                        } else if (i == ki1Var.g0) {
                            i4 = ((e) ki1Var).currentAccount;
                            yh1Var.a(i4, ki1Var.s, false);
                            araVar.l(ue6.M0(ki1Var.J0(), null), false);
                            if (ki1Var.b < ki1Var.I0()) {
                                yh1Var.e(ki1Var.I0());
                            } else {
                                yh1Var.e(0);
                            }
                            yh1Var.c(bh3.f(ki1Var.E), bh3.A(ki1Var.E), false);
                            return;
                        } else if (i == ki1Var.i0) {
                            i3 = ((e) ki1Var).currentAccount;
                            yh1Var.a(i3, ki1Var.s, false);
                            araVar.l(ue6.M0(ki1Var.E0(), null), false);
                            if (ki1Var.b < ki1Var.K0()) {
                                yh1Var.e(ki1Var.K0());
                            } else {
                                yh1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = ki1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                yh1Var.c(ki1Var.G0(stickerSet2), false, false);
                                return;
                            } else {
                                yh1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == ki1Var.k0) {
                            araVar.l(ue6.M0(ki1Var.P0(), null), false);
                            yh1Var.e(0);
                            TLRPC.ChatFull N02 = ki1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                yh1Var.d(ki1Var.F0(stickerSet));
                                return;
                            } else {
                                yh1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    spb spbVar = (spb) view;
                    if (i == ki1Var.f0) {
                        spbVar.k(ue6.M0(2131752286, null), false);
                        return;
                    }
                    spbVar.k(ue6.M0(ki1Var.S0(), null), false);
                    if (ki1Var.b < ki1Var.C0()) {
                        spbVar.j(ki1Var.C0());
                        return;
                    } else {
                        spbVar.j(0);
                        return;
                    }
                }
                ((j88) view).a(ki1Var.s, false);
                return;
            }
            ((bi1) view).a(ki1Var.f, false);
            return;
        }
        di1 di1Var = (di1) view;
        r78 r78Var = di1Var.a;
        ci1 ci1Var = di1Var.b;
        i2 = ((e) ki1Var).currentAccount;
        r78Var.b(i2, ki1Var.s, false);
        ci1Var.b(ki1Var.s, false);
        ci1Var.d(ki1Var.x, false, false);
        ci1Var.setForum(ki1Var.U0());
        ci1Var.e(bh3.f(ki1Var.E), false, false);
        ci1Var.a(ki1Var.f);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        vsb vsbVar;
        vsb vsbVar2;
        vsb vsbVar3;
        int i2;
        vsb vsbVar4;
        int i3;
        vsb vsbVar5;
        ii1 ii1Var;
        vsb vsbVar6;
        int i4;
        vsb vsbVar7;
        wn5 wn5Var;
        vsb vsbVar8;
        int i5;
        ki1 ki1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ki1Var.getParentActivity();
            wn5Var = ((e) ki1Var).parentLayout;
            int L0 = ki1Var.L0();
            long j = ki1Var.a;
            vsbVar8 = ((e) ki1Var).resourceProvider;
            svb svbVar = new svb(parentActivity, wn5Var, L0, j, vsbVar8);
            svbVar.G = true;
            svbVar.setImportantForAccessibility(4);
            svbVar.x = ki1Var;
            Drawable drawable = ki1Var.I;
            i5 = ((e) ki1Var).currentAccount;
            Drawable e = ar8.e(drawable, i5, ki1Var.G, ki1Var.K);
            ki1Var.I = e;
            svbVar.setOverrideBackground(e);
            ii1Var = svbVar;
        } else if (i == 2) {
            Activity parentActivity2 = ki1Var.getParentActivity();
            i4 = ((e) ki1Var).currentAccount;
            vsbVar7 = ((e) ki1Var).resourceProvider;
            ii1 ii1Var2 = new ii1(i4, vsbVar7, parentActivity2);
            ii1Var2.setWithRemovedStub(true);
            String h = dg2.h(ki1Var.G);
            if (h == null && ki1Var.G == null && ki1Var.H != null) {
                h = "❌";
            }
            ii1Var2.a(h, false);
            ii1Var2.setGalleryWallpaper(ki1Var.H);
            ii1Var2.setOnEmoticonSelected(new phc(this) {
                public final xh1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    xh1 xh1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ki1 ki1Var2 = xh1Var.c;
                            if (str == null) {
                                ki1Var2.G = ki1Var2.H;
                            } else if (str.equals("❌")) {
                                ki1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ki1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ki1Var2.G.settings.emoticon = str;
                            }
                            ki1Var2.d1(true);
                            ki1Var2.g1(true);
                            return;
                        default:
                            ki1 ki1Var3 = xh1Var.c;
                            ki1Var3.s = ((Integer) obj).intValue();
                            if (ki1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                ki1Var3.E = null;
                            }
                            ki1Var3.d1(true);
                            ki1Var3.h1();
                            ki1Var3.f1(true);
                            return;
                    }
                }
            });
            ii1Var = ii1Var2;
        } else if (i == 5) {
            ii1Var = new spb(ki1Var.getParentActivity(), ki1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = ki1Var.getParentActivity();
            vsbVar6 = ((e) ki1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = vsbVar6;
            ara araVar = new ara(parentActivity3);
            frameLayout.a = araVar;
            araVar.setTextSize(16);
            xtb.W(araVar, zsb.G6, vsbVar6);
            frameLayout.addView(araVar, rxe.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new tl(gl.M(24.0f), 13, frameLayout, false);
            ii1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = ki1Var.getParentActivity();
            i3 = ((e) ki1Var).currentAccount;
            vsbVar5 = ((e) ki1Var).resourceProvider;
            bi1 bi1Var = new bi1(i3, vsbVar5, parentActivity4);
            bi1Var.b.setOnItemClickListener(new l0(this, bi1Var, (byte) 6));
            ii1Var = bi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = ki1Var.getParentActivity();
            i2 = ((e) ki1Var).currentAccount;
            vsbVar4 = ((e) ki1Var).resourceProvider;
            j88 j88Var = new j88(0, i2, vsbVar4, parentActivity5);
            j88Var.setDivider(false);
            j88Var.setOnColorClick(new phc(this) {
                public final xh1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    xh1 xh1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ki1 ki1Var2 = xh1Var.c;
                            if (str == null) {
                                ki1Var2.G = ki1Var2.H;
                            } else if (str.equals("❌")) {
                                ki1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ki1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ki1Var2.G.settings.emoticon = str;
                            }
                            ki1Var2.d1(true);
                            ki1Var2.g1(true);
                            return;
                        default:
                            ki1 ki1Var3 = xh1Var.c;
                            ki1Var3.s = ((Integer) obj).intValue();
                            if (ki1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                ki1Var3.E = null;
                            }
                            ki1Var3.d1(true);
                            ki1Var3.h1();
                            ki1Var3.f1(true);
                            return;
                    }
                }
            });
            ii1Var = j88Var;
        } else if (i == 1) {
            FrameLayout di1Var = new di1(ki1Var, ki1Var.getParentActivity());
            ii1Var = di1Var;
            if (ki1Var.d) {
                di1Var.setTag(-33024);
                ii1Var = di1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = ki1Var.getParentActivity();
            vsbVar3 = ((e) ki1Var).resourceProvider;
            ii1Var = new li5(parentActivity6, vsbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = ki1Var.getParentActivity();
            vsbVar2 = ((e) ki1Var).resourceProvider;
            ii1Var = new t78(vsbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = ki1Var.getParentActivity();
            vsbVar = ((e) ki1Var).resourceProvider;
            rm4 rm4Var = new rm4(parentActivity8, vsbVar);
            rm4Var.setIsSingleCell(true);
            rm4Var.setViewType(35);
            ii1Var = rm4Var;
        } else {
            ii1Var = new iqb(ki1Var.getParentActivity());
        }
        return new vc9(ii1Var);
    }

    @Override
    public final void y(vc9 vc9Var) {
        View view = vc9Var.a;
        boolean z = view instanceof di1;
        ki1 ki1Var = this.c;
        if (z) {
            ci1 ci1Var = ((di1) view).b;
            TLRPC.EmojiStatus emojiStatus = ki1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                ci1Var.c(vf7.a(emojiStatus), false);
                ci1Var.d(((TLRPC.TL_emojiStatusCollectible) ki1Var.E).pattern_document_id, true, false);
            } else {
                ci1Var.b(ki1Var.s, false);
                ci1Var.d(ki1Var.x, false, false);
            }
            ci1Var.e(bh3.f(ki1Var.E), bh3.A(ki1Var.E), false);
            ci1Var.setForum(ki1Var.U0());
            ci1Var.a(ki1Var.f);
        } else if (view instanceof svb) {
            ((svb) view).setOverrideBackground(ki1Var.I);
        } else {
            ki1.e1(view);
        }
    }
}
