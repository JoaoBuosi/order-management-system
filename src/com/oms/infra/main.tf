provider "aws" {
  region = "us-east-1"
}

resource "aws_security_group" "oms_sg" {
  name = "oms-sg"

  ingress {
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  ingress {
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}

resource "aws_instance" "oms_ec2" {
  ami           = "ami-0e001c9271cf7f3b9" # Amazon Linux 2 (us-east-1)
  instance_type = "t2.micro"
  security_groups = [aws_security_group.oms_sg.name]

  tags = {
    Name = "oms-ec2"
  }
}
