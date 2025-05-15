package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JOptionPane;

import views.DashboardAdminUser;

public class DashboardControllers {
	private DashboardAdminUser dashboardAdminUser;
	private int roleid;
	private LoginControllers logcontrol;

	public DashboardControllers(int role_id, int userid) {
		this.roleid = role_id;
		dashboardAdminUser = new DashboardAdminUser(role_id, userid);
		this.handleButton();

	}

	public void handleButton() {
		dashboardAdminUser.getOrderText().addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (roleid == 1) {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "1");
				}

			}
		}

		);

		dashboardAdminUser.getUserText().addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				if (roleid == 1) {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "2");
				} else {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "6");
				}

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}
		});

		dashboardAdminUser.getProductText().addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (roleid == 1) {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "3");
				} else {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "3");
				}

			}
		});

		dashboardAdminUser.getSalaryText().addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (roleid == 1) {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "4");
				} else {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "6");
				}
			}
		});

		dashboardAdminUser.getCalendertext().addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (roleid == 1) {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "5");
				} else {
					dashboardAdminUser.getCardlayout().show(dashboardAdminUser.getLayoutMain(), "5");
				}
			}
		});

		dashboardAdminUser.getLogoutText().addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				// Hiển thị hộp thoại xác nhận đăng xuất
				int option = JOptionPane.showConfirmDialog(dashboardAdminUser, "Có muốn đăng xuất không?", "Đăng xuất",
						JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (option == JOptionPane.YES_OPTION) {
					dashboardAdminUser.dispose();
					new LoginControllers();
				}
			}

			@Override
			public void mousePressed(MouseEvent e) {
				// Không xử lý sự kiện này
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				// Không xử lý sự kiện này
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// Không xử lý sự kiện này
			}

			@Override
			public void mouseExited(MouseEvent e) {
				// Không xử lý sự kiện này
			}
		});

		dashboardAdminUser.getBtnInfo().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				new views.UserInfoFrame(dashboardAdminUser.getiDuser(), roleid);
			}
		});

	}

}