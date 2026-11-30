package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y06 implements gfc {
    public final byte a;
    public final LaunchActivity b;
    public final sh5 c;
    public final Long d;

    public y06(LaunchActivity launchActivity, sh5 sh5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = sh5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        sh5 sh5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    e31 Y = e31.Y();
                    if (Y != null) {
                        ks2.v(null, 2131744252, Y, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    e31 Y2 = e31.Y();
                    if (Y2 != null) {
                        ks2.v(null, 2131744252, Y2, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    cfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.y();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    e31 Y3 = e31.Y();
                    if (Y3 != null) {
                        ks2.v(null, 2131744252, Y3, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    e31 Y4 = e31.Y();
                    if (Y4 != null) {
                        ks2.v(null, 2131744252, Y4, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    cfb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.y();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
