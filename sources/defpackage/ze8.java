package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ze8 implements re, q61 {
    public final byte a;
    public final tg8 b;

    public ze8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void g(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        dxb dxbVar;
        flc flcVar;
        l2d l2dVar;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                sg8 sg8Var = tg8Var.s1;
                dxb dxbVar2 = null;
                if (sg8Var.f && (storyItem = sg8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        y6c y6cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wg6 wg6Var = wg6.Q;
                        if (wg6Var != null && wg6Var.i(y6cVar)) {
                            wg6.Q.h();
                            if (wg6.Q != null) {
                                wg6.Q = null;
                                ex7.f(tg8Var.g2).k(178, Long.valueOf(wg6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                if (storyItem2 instanceof ifb) {
                    jfb jfbVar = ((ifb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    jfbVar.getClass();
                    jfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    tg8 tg8Var2 = sg8Var.k;
                    xfb xfbVar = tg8Var2.w1;
                    long j = tg8Var2.f1;
                    sp6 sp6Var = xfbVar.i;
                    int i2 = xfbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                dxb dxbVar3 = dxbVar2;
                                dxbVar = dxbVar3;
                                flcVar = (flc) sp6Var.f(j);
                                l2dVar = dxbVar3;
                            } else if (j >= 0) {
                                l2d c2 = mk7.w1(i2).c2(j);
                                if (c2 != null) {
                                    l2dVar = c2;
                                    flcVar = c2.stories;
                                    dxbVar = dxbVar2;
                                } else {
                                    dxbVar = dxbVar2;
                                    l2dVar = c2;
                                    flcVar = dxbVar;
                                }
                            } else {
                                dxb P0 = mk7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    dxbVar = P0;
                                    flcVar = P0.stories;
                                    l2dVar = dxbVar2;
                                } else {
                                    dxb dxbVar4 = dxbVar2;
                                    dxbVar = P0;
                                    flcVar = dxbVar4;
                                    l2dVar = dxbVar4;
                                }
                            }
                            if (flcVar != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < flcVar.stories.size()) {
                                        if (flcVar.stories.get(i4).id == storyItem2.id) {
                                            flcVar.stories.remove(i4);
                                            if (flcVar.stories.size() == 0) {
                                                if (!xfbVar.L(j)) {
                                                    sp6Var.l(j);
                                                    xfbVar.g.remove(flcVar);
                                                    xfbVar.h.remove(flcVar);
                                                }
                                                if (j > 0) {
                                                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                                                    if (O0 != null) {
                                                        O0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (dxbVar != null) {
                                cn7.c0(i2).U1(dxbVar, false);
                            }
                            if (l2dVar != 0) {
                                cn7.c0(i2).r2(l2dVar, false);
                            }
                            i3++;
                            dxbVar2 = null;
                        }
                        ade adeVar = new ade();
                        adeVar.peer = mk7.w1(i2).n1(j);
                        adeVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(adeVar, new afb(xfbVar, (byte) 3));
                        igb igbVar = xfbVar.k;
                        igbVar.b.a.b(new ggb(igbVar, j, storyItem2.id, (byte) 0));
                        ex7.f(i2).k(334, new Object[0]);
                        mk7.w1(i2).B();
                        xfbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    wfb wfbVar = sg8Var.b;
                    if (wfbVar != null) {
                        wfbVar.a();
                    }
                }
                tg8Var.b1();
                if (tg8Var.o1 && tg8Var.e1 == 0) {
                    ((cmb) tg8Var.u1).j();
                    return;
                }
                int i5 = tg8Var.n1;
                int i6 = tg8Var.e1;
                if (i5 >= i6) {
                    tg8Var.n1 = i6 - 1;
                } else if (i5 < 0) {
                    tg8Var.n1 = 0;
                }
                tg8Var.W0(false);
                lmb lmbVar = tg8Var.n0;
                if (lmbVar != null) {
                    lmbVar.n();
                    return;
                }
                return;
            default:
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.I();
                    return;
                }
                return;
        }
    }
}
