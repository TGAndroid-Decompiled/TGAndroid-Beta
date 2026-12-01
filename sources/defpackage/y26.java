package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y26 implements vhc {
    public final byte a;
    public final LaunchActivity b;
    public final tj5 c;
    public final Long d;

    public y26(LaunchActivity launchActivity, tj5 tj5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = tj5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        tj5 tj5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    tj5Var.run();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    p31 Y = p31.Y();
                    if (Y != null) {
                        et2.u(null, 2131744250, Y, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    p31 Y2 = p31.Y();
                    if (Y2 != null) {
                        et2.u(null, 2131744250, Y2, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    ohb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    p31 Y3 = p31.Y();
                    if (Y3 != null) {
                        et2.u(null, 2131744250, Y3, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    p31 Y4 = p31.Y();
                    if (Y4 != null) {
                        et2.u(null, 2131744250, Y4, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    ohb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
