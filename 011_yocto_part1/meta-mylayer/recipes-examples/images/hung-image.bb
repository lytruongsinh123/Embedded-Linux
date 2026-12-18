require recipes-core/images/core-image-minimal.bb

# Add our needed applications
IMAGE_INSTALL += "usbutils"

IMAGE_FEATURES = "ssh-server-dropbear debug-tweaks"

IMAGE_INSTALL_append = " myhello"