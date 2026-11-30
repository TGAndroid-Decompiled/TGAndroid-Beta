package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class y78 implements fd, x41 {
    public final byte a;
    public final t98 b;

    public y78(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.J0();
        }
    }

    @Override
    public final void u(id idVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                s98 s98Var = t98Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (s98Var.f && (storyItem = s98Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        fc6 fc6Var = fc6.N;
                        if (fc6Var != null && fc6Var.i(inputGroupCall)) {
                            fc6.N.h();
                            if (fc6.N != null) {
                                fc6.N = null;
                                lq7.f(t98Var.s2).k(176, Long.valueOf(fc6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = s98Var.a;
                if (storyItem2 instanceof l9b) {
                    m9b m9bVar = ((l9b) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    m9bVar.getClass();
                    m9bVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    t98 t98Var2 = s98Var.k;
                    z9b z9bVar = t98Var2.I1;
                    long j = t98Var2.r1;
                    ik6 ik6Var = z9bVar.i;
                    int i2 = z9bVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) ik6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ef7.s1(i2).Y1(j);
                                if (Y1 != null) {
                                    userFull = Y1;
                                    peerStories = Y1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = Y1;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = ef7.s1(i2).N0(-j);
                                if (N0 != null) {
                                    chatFull = N0;
                                    peerStories = N0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = N0;
                                    peerStories = chatFull4;
                                    userFull = chatFull4;
                                }
                            }
                            if (peerStories != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < peerStories.stories.size()) {
                                        if (peerStories.stories.get(i4).id == storyItem2.id) {
                                            peerStories.stories.remove(i4);
                                            if (peerStories.stories.size() == 0) {
                                                if (!z9bVar.L(j)) {
                                                    ik6Var.l(j);
                                                    z9bVar.g.remove(peerStories);
                                                    z9bVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
                                                    if (M0 != null) {
                                                        M0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (chatFull != null) {
                                uh7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                uh7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ef7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new d9b(z9bVar, (byte) 3));
                        kab kabVar = z9bVar.k;
                        kabVar.b.a.c(new iab(kabVar, j, storyItem2.id, (byte) 0));
                        lq7.f(i2).k(328, new Object[0]);
                        ef7.s1(i2).B();
                        z9bVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    y9b y9bVar = s98Var.b;
                    if (y9bVar != null) {
                        y9bVar.a();
                    }
                }
                t98Var.h1();
                if (t98Var.A1 && t98Var.q1 == 0) {
                    ((agb) t98Var.G1).j();
                    return;
                }
                int i5 = t98Var.z1;
                int i6 = t98Var.q1;
                if (i5 >= i6) {
                    t98Var.z1 = i6 - 1;
                } else if (i5 < 0) {
                    t98Var.z1 = 0;
                }
                t98Var.c1(false);
                jgb jgbVar = t98Var.z0;
                if (jgbVar != null) {
                    jgbVar.m();
                    return;
                }
                return;
            default:
                m88 m88Var = t98Var.R1;
                if (m88Var != null) {
                    m88Var.G();
                    return;
                }
                return;
        }
    }
}
