package defpackage;
public abstract class z29 extends ta1 implements m16 {
    public final boolean a;

    public z29(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z29.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final m16 getReflected() {
        if (!this.a) {
            j16 compute = compute();
            if (compute != this) {
                return (m16) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ucc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final j16 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z29) {
            z29 z29Var = (z29) obj;
            if (getOwner().equals(z29Var.getOwner()) && getName().equals(z29Var.getName()) && getSignature().equals(z29Var.getSignature()) && yv5.a(getBoundReceiver(), z29Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof m16)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        j16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
