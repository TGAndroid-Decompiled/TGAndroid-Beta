package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class zeb implements vkb {
    public final hf9 a;
    public final tz8 b;
    public final int[] c;
    public final boolean d;
    public yeb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public zeb(hf9 hf9Var, boolean z) {
        this.c = new int[2];
        this.a = hf9Var;
        this.d = z;
        this.b = null;
    }

    public static zeb a(hf9 hf9Var) {
        return new zeb(hf9Var, false);
    }

    public final void b(wkb wkbVar) {
        View view = wkbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof xeb) {
            int[] iArr = this.c;
            ((xeb) view).b(iArr);
            wkbVar.h = iArr[0];
            wkbVar.i = iArr[1] - this.s;
        } else if (view instanceof an0) {
            wkbVar.h = ((an0) view).g3;
            wkbVar.i = (view.getMeasuredHeight() - wkbVar.g.getPaddingBottom()) - this.s;
        } else {
            wkbVar.h = view.getPaddingTop();
            wkbVar.i = (wkbVar.g.getMeasuredHeight() - wkbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void h(boolean z) {
        yeb yebVar = this.e;
        if (yebVar != null) {
            yebVar.h(z);
        }
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, wkb wkbVar) {
        zi3 zi3Var;
        ViewGroup viewGroup;
        boolean z;
        tkb tkbVar = null;
        wkbVar.a = null;
        wkbVar.b = null;
        wkbVar.c = null;
        wkbVar.e = null;
        hf9 hf9Var = this.a;
        if (hf9Var != null && (hf9Var.getParent() instanceof zi3)) {
            zi3Var = (zi3) hf9Var.getParent();
        } else {
            zi3Var = null;
        }
        if (zi3Var != null && !zi3Var.g()) {
            viewGroup = zi3Var.r;
        } else {
            viewGroup = hf9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof yi3) {
                    yi3 yi3Var = (yi3) childAt;
                    if (yi3Var.F == j) {
                        wkbVar.a = childAt;
                        wkbVar.b = yi3Var.r;
                        wkbVar.m = yi3Var.P;
                        wkbVar.d = yi3Var.S;
                        zi3 zi3Var2 = (zi3) yi3Var.getParent().getParent();
                        wkbVar.g = zi3Var2;
                        wkbVar.i = 0.0f;
                        wkbVar.h = 0.0f;
                        wkbVar.k = 1.0f;
                        if (yi3Var.H && zi3Var2.g()) {
                            wkbVar.f = new hoa(new Path(), (byte) 18);
                            return true;
                        }
                        wkbVar.f = tkbVar;
                        return true;
                    }
                } else if (childAt instanceof yh3) {
                    yh3 yh3Var = (yh3) childAt;
                    ImageReceiver imageReceiver = yh3Var.Y1;
                    qh3 qh3Var = yh3Var.u0;
                    int i5 = (yh3Var.getDialogId() > j ? 1 : (yh3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && yh3Var.U())) {
                        wkbVar.a = childAt;
                        wkbVar.m = qh3Var;
                        wkbVar.b = imageReceiver;
                        wkbVar.g = (View) yh3Var.getParent();
                        if (z2) {
                            wkbVar.l = imageReceiver;
                            boolean z3 = qh3Var.w;
                        }
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    if (vd2Var.getMessageObject().f1() == i) {
                        wkbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            wkbVar.c = vd2Var.V7;
                        } else {
                            wkbVar.c = vd2Var.getPhotoImage();
                        }
                        wkbVar.g = (View) vd2Var.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.getMessageObject().f1() == i) {
                        wkbVar.a = childAt;
                        if (pm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            wkbVar.b = pm1Var.getPhotoImage();
                        } else {
                            wkbVar.c = pm1Var.getPhotoImage();
                        }
                        wkbVar.g = (View) pm1Var.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if ((childAt instanceof ora) && hf9Var != null) {
                    ora oraVar = (ora) childAt;
                    pa7 messageObject = oraVar.getMessageObject();
                    if ((oraVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.x4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        oe9 fastScroll = hf9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        wkbVar.a = childAt;
                        wkbVar.c = oraVar.c;
                        wkbVar.e = new ic8(oraVar, fastScroll, iArr, (byte) 15);
                        wkbVar.g = (View) oraVar.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof kjc) {
                    kjc kjcVar = (kjc) childAt;
                    if (kjcVar.getDialogId() == j) {
                        uc0 uc0Var = kjcVar.a;
                        wkbVar.a = uc0Var;
                        wkbVar.m = kjcVar.U;
                        wkbVar.b = uc0Var.getImageReceiver();
                        wkbVar.g = (View) kjcVar.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof kb9) {
                    kb9 kb9Var = (kb9) childAt;
                    lf0 lf0Var = kb9Var.h;
                    if (kb9Var.E != j) {
                        continue;
                    } else {
                        if (lf0Var != null && lf0Var.getImageReceiver() != null && lf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (kb9Var.n == i2 && z) {
                            wkbVar.a = lf0Var;
                            wkbVar.c = lf0Var.getImageReceiver();
                            wkbVar.g = (View) kb9Var.getParent();
                            float alphaInternal = kb9Var.getAlphaInternal() * kb9Var.getAlpha();
                            wkbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                wkbVar.j = paint;
                                paint.setColor(nwb.w0(nwb.h5, kb9Var.getResourcesProvider()));
                            }
                            b(wkbVar);
                            return true;
                        } else if (!z) {
                            jb9 jb9Var = kb9Var.c;
                            wkbVar.a = jb9Var;
                            wkbVar.m = kb9Var.F;
                            wkbVar.b = jb9Var.getImageReceiver();
                            wkbVar.g = (View) kb9Var.getParent();
                            float alphaInternal2 = kb9Var.getAlphaInternal() * kb9Var.getAlpha();
                            wkbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                wkbVar.j = paint2;
                                paint2.setColor(nwb.w0(nwb.h5, kb9Var.getResourcesProvider()));
                            }
                            b(wkbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof m39) {
                    m39 m39Var = (m39) childAt;
                    if (m39Var.getDialogId() == j) {
                        wkbVar.a = m39Var;
                        wkbVar.m = m39Var.v0;
                        wkbVar.b = m39Var.n;
                        wkbVar.g = (View) m39Var.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof kab) {
                    kab kabVar = (kab) childAt;
                    if (kabVar.getPostInfo().b() == i2) {
                        wkbVar.a = kabVar.getImageView();
                        wkbVar.m = kabVar.getStoryAvatarParams();
                        wkbVar.c = kabVar.getImageView().getImageReceiver();
                        wkbVar.g = (View) kabVar.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else if (childAt instanceof jp6) {
                    jp6 jp6Var = (jp6) childAt;
                    if (jp6Var.getStoryItem() != null && jp6Var.getStoryItem().dialogId == j && jp6Var.getStoryItem().messageId == i) {
                        wkbVar.a = jp6Var.getAvatarImageView();
                        wkbVar.m = jp6Var.getStoryAvatarParams();
                        wkbVar.b = jp6Var.getAvatarImageView().getImageReceiver();
                        wkbVar.g = (View) jp6Var.getParent();
                        wkbVar.k = 1.0f;
                        b(wkbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                tkbVar = null;
            }
        }
        return false;
    }

    @Override
    public final void p(long j, int i, rd8 rd8Var) {
        ArrayList arrayList;
        int i2 = 0;
        hf9 hf9Var = this.a;
        if (hf9Var != null) {
            if (hf9Var.getParent() instanceof zi3) {
                zi3 zi3Var = (zi3) hf9Var.getParent();
                if (zi3Var.k(j)) {
                    zi3Var.c0.add(rd8Var);
                    return;
                } else {
                    rd8Var.run();
                    return;
                }
            } else if (hf9Var.getParent() instanceof xba) {
                xba xbaVar = (xba) hf9Var.getParent();
                eh4 eh4Var = xbaVar.y;
                tba tbaVar = xbaVar.x;
                if (tbaVar != null && (arrayList = tbaVar.c) != null && eh4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            qba qbaVar = (qba) arrayList.get(i2);
                            if (qbaVar != null) {
                                TL_stories.StoryReaction storyReaction = qbaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && gi3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = eh4Var.K0();
                        int M0 = eh4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            eh4Var.g1(i2, bm.M(60.0f));
                            hf9Var.post(rd8Var);
                            return;
                        }
                    }
                }
                rd8Var.run();
                return;
            }
        }
        if (this.d) {
            reb O1 = xi7.s1(njc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            dv7.f(O1.a).k(dv7.A5, new Object[0]);
        }
        rd8Var.run();
    }

    public zeb(tz8 tz8Var) {
        this.c = new int[2];
        this.b = tz8Var;
        this.a = null;
    }
}
