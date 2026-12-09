package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class ykb extends VideoPlayerHolderBase {
    public boolean a;
    public final zkb b;

    public ykb(zkb zkbVar, SurfaceView surfaceView, rkb rkbVar) {
        this.b = zkbVar;
        if (zkbVar.a) {
            with(surfaceView);
        } else {
            with(rkbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        zkb zkbVar = this.b;
        k40 k40Var = zkbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && zkbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                bm.f3(new Runnable(this) {
                    public final ykb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        ykb ykbVar = this.b;
                        switch (b) {
                            case 0:
                                ie8 w = ykbVar.b.w();
                                if (w != null) {
                                    he8 he8Var = w.o1;
                                    if (he8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        k10.q(he8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ie8 w2 = ykbVar.b.w();
                                if (w2 != null) {
                                    he8 he8Var2 = w2.o1;
                                    if (he8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        k10.q(he8Var2.a.id, sb2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            if (this.a && i == 3) {
                this.a = false;
                bm.f3(new Runnable(this) {
                    public final ykb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        ykb ykbVar = this.b;
                        switch (b) {
                            case 0:
                                ie8 w = ykbVar.b.w();
                                if (w != null) {
                                    he8 he8Var = w.o1;
                                    if (he8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        k10.q(he8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ie8 w2 = ykbVar.b.w();
                                if (w2 != null) {
                                    he8 he8Var2 = w2.o1;
                                    if (he8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        k10.q(he8Var2.a.id, sb2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
    }
}
