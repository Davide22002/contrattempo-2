package it.contrattempo.client;

import it.contrattempo.entity.Orologiaio;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class OrologiaioModel extends HierarchicalModel<Orologiaio> {
    private final ModelPart base;

    public OrologiaioModel(ModelPart base) { this.base = base; }

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("gamba_sx", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, 0F, -1.5F, 3F, 20F, 3F), PartPose.offset(3F, 4F, 0F));
        root.addOrReplaceChild("gamba_dx", CubeListBuilder.create().texOffs(12, 0).addBox(-1.5F, 0F, -1.5F, 3F, 20F, 3F), PartPose.offset(-3F, 4F, 0F));
        root.addOrReplaceChild("corpo", CubeListBuilder.create().texOffs(24, 0).addBox(-5F, -16F, -3F, 10F, 16F, 6F).texOffs(56, 0).addBox(-3F, -13F, -4F, 6F, 6F, 1F), PartPose.offset(0F, 4F, 0F));
        root.addOrReplaceChild("testa", CubeListBuilder.create().texOffs(70, 0).addBox(-6F, -12F, -2F, 12F, 12F, 4F).texOffs(0, 23).addBox(-7F, -13F, -1F, 14F, 1F, 2F).texOffs(32, 23).addBox(-7F, 0F, -1F, 14F, 1F, 2F).texOffs(64, 23).addBox(-7F, -12F, -1F, 1F, 12F, 2F).texOffs(70, 23).addBox(6F, -12F, -1F, 1F, 12F, 2F).texOffs(76, 23).addBox(-0.5F, -11F, -3F, 1F, 6F, 1F).texOffs(80, 23).addBox(0F, -6F, -3F, 4F, 1F, 1F), PartPose.offset(0F, -12F, 0F));
        root.addOrReplaceChild("braccio_sx", CubeListBuilder.create().texOffs(90, 23).addBox(-1F, -1F, -1F, 2F, 18F, 2F).texOffs(98, 23).addBox(-2F, 17F, -1F, 4F, 3F, 2F).texOffs(110, 23).addBox(-1F, 20F, -0.5F, 2F, 6F, 1F), PartPose.offset(7F, -10F, 0F));
        root.addOrReplaceChild("braccio_dx", CubeListBuilder.create().texOffs(116, 23).addBox(-1F, -1F, -1F, 2F, 14F, 2F).texOffs(0, 43).addBox(-2.5F, 13F, -1F, 5F, 3F, 2F).texOffs(14, 43).addBox(-1F, 16F, -0.5F, 2F, 4F, 1F), PartPose.offset(-7F, -10F, 0F));
        root.addOrReplaceChild("ingranaggio", CubeListBuilder.create().texOffs(20, 43).addBox(-6F, -1F, 0F, 12F, 2F, 1F).texOffs(46, 43).addBox(-1F, -6F, 0F, 2F, 12F, 1F).texOffs(52, 43).addBox(-4F, -4F, 0F, 8F, 8F, 1F), PartPose.offset(0F, -6F, 5F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    private ModelPart part(String n) { return base.getChild(n); }

    @Override
    public ModelPart root() { return base; }

    @Override
    public void setupAnim(Orologiaio e, float limb, float amount, float age, float yaw, float pitch) {
        float giro = e.angolo() * ((float) Math.PI / 180F);
        part("gamba_sx").xRot = Mth.cos(limb * 0.6F) * amount;
        part("gamba_dx").xRot = -Mth.cos(limb * 0.6F) * amount;
        part("testa").yRot = yaw * ((float) Math.PI / 180F);
        part("testa").xRot = pitch * ((float) Math.PI / 180F);
        part("ingranaggio").zRot = age * 0.08F;
        boolean furia = e.inFuria();
        part("braccio_sx").zRot = furia ? giro : -0.15F;
        part("braccio_dx").zRot = furia ? giro + (float) Math.PI : 0.15F;
    }
}
